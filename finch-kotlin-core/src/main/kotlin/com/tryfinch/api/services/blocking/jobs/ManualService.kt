// File generated from our OpenAPI spec by Stainless.

package com.tryfinch.api.services.blocking.jobs

import com.google.errorprone.annotations.MustBeClosed
import com.tryfinch.api.core.ClientOptions
import com.tryfinch.api.core.RequestOptions
import com.tryfinch.api.core.http.HttpResponseFor
import com.tryfinch.api.models.JobManualRetrieveParams
import com.tryfinch.api.models.ManualAsyncJob

interface ManualService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): ManualService

    /**
     * Check the status and outcome of a job by `job_id`. This includes all deductions jobs
     * including those for both automated and assisted integrations. `finch_code` is not only for
     * errors. A successful individual result (`201` or `200`) may include `finch_code:
     * pending_employer_approval` when the payroll system may still require an admin to approve the
     * deduction change. The job `status` stays `complete`. Finch does not send a later
     * confirmation. To confirm the change took effect, read the enrollment back until it matches
     * the requested change.
     */
    fun retrieve(
        jobId: String,
        params: JobManualRetrieveParams = JobManualRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ManualAsyncJob = retrieve(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: JobManualRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ManualAsyncJob

    /** @see retrieve */
    fun retrieve(jobId: String, requestOptions: RequestOptions): ManualAsyncJob =
        retrieve(jobId, JobManualRetrieveParams.none(), requestOptions)

    /** A view of [ManualService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: (ClientOptions.Builder) -> Unit): ManualService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /jobs/manual/{job_id}`, but is otherwise the same as
         * [ManualService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            jobId: String,
            params: JobManualRetrieveParams = JobManualRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ManualAsyncJob> =
            retrieve(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: JobManualRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ManualAsyncJob>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            jobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ManualAsyncJob> =
            retrieve(jobId, JobManualRetrieveParams.none(), requestOptions)
    }
}
