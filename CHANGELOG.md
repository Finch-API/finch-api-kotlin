# Changelog

## [9.10.0](https://github.com/Finch-API/finch-api-kotlin/compare/v9.9.0...v9.10.0) (2026-12-17)


### Features

* **benefits:** don't reuse an unenroll task when the stop date changes - DDR-1360 ([28c4ba2](https://github.com/Finch-API/finch-api-kotlin/commit/28c4ba21fc5a0fb9b752f49f992c3fd14524486a))

## [9.9.0](https://github.com/Finch-API/finch-api-kotlin/compare/v9.8.4...v9.9.0) (2026-12-11)


### Features

* **benefit-plan-admin:** accept coverage date, individual and plan filters on the list endpoints [DDR-1177] ([c3e829b](https://github.com/Finch-API/finch-api-kotlin/commit/c3e829bc65b38885f80479cfe23b1cea3182a36e))
* **benefits:** report pending employer approval on Paycom deduction jobs ([2870683](https://github.com/Finch-API/finch-api-kotlin/commit/2870683f0991e63480e0b33f390362dd8821f167))
* **benefits:** return 422 when no payroll codes are mapped on benefits read [DDR-1016] ([f52e367](https://github.com/Finch-API/finch-api-kotlin/commit/f52e3674bebf28fc64d0a60592bce210a31e7c9a))
* **manual_task:** expose sla_deadline on GET /jobs/manual/{job_id} [DDR-705] ([4741e85](https://github.com/Finch-API/finch-api-kotlin/commit/4741e85552ccaab87a298d050f41cde98cf4e501))


### Bug Fixes

* **connect:** only auto-pick auth methods enabled for the application - DDR-1232 ([a200bdf](https://github.com/Finch-API/finch-api-kotlin/commit/a200bdfafedab469de44df3b574e9f1c5c2019aa))
* **connect:** treat allow_multi_account_connections as always true ([7660b52](https://github.com/Finch-API/finch-api-kotlin/commit/7660b5231097ce474012b92ffc068a53b2655096))


### Chores

* **codeowners:** DEVOPS-390 Transfer SDK ownership to Data Delivery ([#3](https://github.com/Finch-API/finch-api-kotlin/issues/3)) ([6709196](https://github.com/Finch-API/finch-api-kotlin/commit/670919656e42e0f56ac15f2643151dbcfce6aa94))
* **codeowners:** DEVOPS-390 Transfer SDK ownership to Data Delivery ([#515](https://github.com/Finch-API/finch-api-kotlin/issues/515)) ([6a8c4fc](https://github.com/Finch-API/finch-api-kotlin/commit/6a8c4fc2112b3d83fb969bd32f166ef4a3e0492d))
* **codeowners:** transfer ownership to data delivery ([6a8c4fc](https://github.com/Finch-API/finch-api-kotlin/commit/6a8c4fc2112b3d83fb969bd32f166ef4a3e0492d))
* **codeowners:** transfer ownership to data delivery ([6709196](https://github.com/Finch-API/finch-api-kotlin/commit/670919656e42e0f56ac15f2643151dbcfce6aa94))


### Documentation

* **ben-admin:** publish dependent coverage start_date, end_date and status [DDR-1297] ([62f8e13](https://github.com/Finch-API/finch-api-kotlin/commit/62f8e136c872334e2a93ecb04053736a42edff88))
* pending employer approval on the manual job ([95b169d](https://github.com/Finch-API/finch-api-kotlin/commit/95b169df9d6fa8cb93ab71060ba10c006fbcd760))
* **spec:** document entity_ids on job-status, forward and sandbox endpoints [DDR-1244] ([cc9f4c5](https://github.com/Finch-API/finch-api-kotlin/commit/cc9f4c5c2807da7b3392f209dfbe838b410b662c))

## [9.8.4](https://github.com/Finch-API/finch-api-kotlin/compare/v9.8.3...v9.8.4) (2026-10-30)


### Documentation

* **spec:** fix OpenAPI lint errors flagged by Unum's Spectral review [DDR-984] ([ff3caf1](https://github.com/Finch-API/finch-api-kotlin/commit/ff3caf13bb96e11faceb2afd20ca3f03d0ef4edf))

## [9.8.3](https://github.com/Finch-API/finch-api-kotlin/compare/v9.8.2...v9.8.3) (2026-10-22)


### Chores

* **api:** rebuild SDK ([6adbfbd](https://github.com/Finch-API/finch-api-kotlin/commit/6adbfbd913410600919041ffc2d53191ebe47467))


### Documentation

* **spec:** clarify redirect_uri requirement on connect and token endpoints [DDR-1050] ([4124e59](https://github.com/Finch-API/finch-api-kotlin/commit/4124e5933377137d0075a93cf1a8b7398b4e280f))
* **spec:** document missing entity_ids error for multi-entity connections [DDR-1051] ([dd9724d](https://github.com/Finch-API/finch-api-kotlin/commit/dd9724d0015bdb90cfbcc075cc134800808e9c45))

## [9.8.2](https://github.com/Finch-API/finch-api-kotlin/compare/v9.8.1...v9.8.2) (2026-10-01)


### Documentation

* **spec:** document phone number format on individual phone_numbers ([d7b97c4](https://github.com/Finch-API/finch-api-kotlin/commit/d7b97c4cbdcc1ddb23c88e86d351645bf7719b9c))

## [9.8.1](https://github.com/Finch-API/finch-api-kotlin/compare/v9.8.0...v9.8.1) (2026-08-21)


### Bug Fixes

* **stainless:** prevent codegen release deadlock - PLAT-3989 ([d079221](https://github.com/Finch-API/finch-api-kotlin/commit/d079221030534c17c1c68a41a38dd32432ac6e15))

## [9.8.0](https://github.com/Finch-API/finch-api-kotlin/compare/v9.7.0...v9.8.0) (2026-08-20)


### Features

* **stainless:** migrate SDK generation from Stainless SaaS to self-hosted stlc - PLAT-3989 ([c55cb7d](https://github.com/Finch-API/finch-api-kotlin/commit/c55cb7dd42b6dbb17c940469055fac47e43ac3c7))

## 9.7.0 (2026-08-07)

Full Changelog: [v9.6.0...v9.7.0](https://github.com/Finch-API/finch-api-kotlin/compare/v9.6.0...v9.7.0)

### Features

* **api:** api update ([abc53fc](https://github.com/Finch-API/finch-api-kotlin/commit/abc53fc2ef71be1099c879ffbcb5285b90de5a46))

## 9.6.0 (2026-08-07)

Full Changelog: [v9.5.0...v9.6.0](https://github.com/Finch-API/finch-api-kotlin/compare/v9.5.0...v9.6.0)

### Features

* **api:** api update ([9c2c50f](https://github.com/Finch-API/finch-api-kotlin/commit/9c2c50f7391ac143c08de465c62bd0e9894ab347))

## 9.5.0 (2026-07-29)

Full Changelog: [v9.4.0...v9.5.0](https://github.com/Finch-API/finch-api-kotlin/compare/v9.4.0...v9.5.0)

### Features

* **api:** api update ([4ba1f6b](https://github.com/Finch-API/finch-api-kotlin/commit/4ba1f6b18c9d0b290f86bcfecdae9575d2552aea))

## 9.4.0 (2026-07-17)

Full Changelog: [v9.3.0...v9.4.0](https://github.com/Finch-API/finch-api-kotlin/compare/v9.3.0...v9.4.0)

### Features

* **api:** api update ([13ee082](https://github.com/Finch-API/finch-api-kotlin/commit/13ee08204dc152300fe27e7ecf806f3050c5afd8))
* **stlc:** configurable CI runner and private-production-repo support in workflow templates ([86e69ad](https://github.com/Finch-API/finch-api-kotlin/commit/86e69ada9999bb241d6d367f7fe0fe67e46ad1b2))

## 9.3.0 (2026-07-15)

Full Changelog: [v9.2.0...v9.3.0](https://github.com/Finch-API/finch-api-kotlin/compare/v9.2.0...v9.3.0)

### Features

* **api:** api update ([82b2d12](https://github.com/Finch-API/finch-api-kotlin/commit/82b2d123fdcd57e043a67d9309e5de7ba20dc352))

## 9.2.0 (2026-07-13)

Full Changelog: [v9.1.0...v9.2.0](https://github.com/Finch-API/finch-api-kotlin/compare/v9.1.0...v9.2.0)

### Features

* **api:** api update ([4a6f6cb](https://github.com/Finch-API/finch-api-kotlin/commit/4a6f6cba55f5db5b363a8ef37ed7e6d86fbc2cf4))

## 9.1.0 (2026-07-01)

Full Changelog: [v9.0.0...v9.1.0](https://github.com/Finch-API/finch-api-kotlin/compare/v9.0.0...v9.1.0)

### Features

* **api:** api update ([e355ad8](https://github.com/Finch-API/finch-api-kotlin/commit/e355ad86198e7aa1228080db06189778ffe2c62e))

## 9.0.0 (2026-06-22)

Full Changelog: [v8.7.0...v9.0.0](https://github.com/Finch-API/finch-api-kotlin/compare/v8.7.0...v9.0.0)

### Features

* **api:** manual updates ([7b00905](https://github.com/Finch-API/finch-api-kotlin/commit/7b00905235ecc69f4c4d2e899fa2a622b39dc4f4))


### Bug Fixes

* **payroll:** pay_statement_item is now a direct subresource of hris instead of company ([357dcc6](https://github.com/Finch-API/finch-api-kotlin/commit/357dcc63f772e099fab97b2326fdd25c23f7d217))

## 8.7.0 (2026-06-18)

Full Changelog: [v8.6.0...v8.7.0](https://github.com/Finch-API/finch-api-kotlin/compare/v8.6.0...v8.7.0)

### Features

* **api:** add register benefits method ([5f4a519](https://github.com/Finch-API/finch-api-kotlin/commit/5f4a51924f5d1a6a4aa2347324d94e6c68a683cb))
* **api:** api update ([11fd449](https://github.com/Finch-API/finch-api-kotlin/commit/11fd449e1bd03e8c72dd5baad296a3ee950d7c24))
* **api:** manual updates ([ecf7d0a](https://github.com/Finch-API/finch-api-kotlin/commit/ecf7d0add3df750e0a7263b506d018bc33d62b0b))


### Bug Fixes

* add security options back to call sites ([720c3e2](https://github.com/Finch-API/finch-api-kotlin/commit/720c3e264fa646cc1031b9ae89477f89d75b719a))


### Chores

* **internal:** codegen related update ([2a13666](https://github.com/Finch-API/finch-api-kotlin/commit/2a136664de926088bc45f7b1ef3b9460a71a953d))

## 8.6.0 (2026-05-12)

Full Changelog: [v8.5.0...v8.6.0](https://github.com/Finch-API/finch-api-kotlin/compare/v8.5.0...v8.6.0)

### Features

* **api:** api update ([68ca045](https://github.com/Finch-API/finch-api-kotlin/commit/68ca045eaca1cd98b060e2c8e7f57bba29d2c68c))
* **api:** api update ([9bab9c1](https://github.com/Finch-API/finch-api-kotlin/commit/9bab9c1f05bf4d57902d0a0e6ffbed87aa86e173))
* **api:** api update ([4c05803](https://github.com/Finch-API/finch-api-kotlin/commit/4c058036a13c1a1ec21d6170b16bd15981f14f12))
* **api:** api update ([f3241e4](https://github.com/Finch-API/finch-api-kotlin/commit/f3241e4931b673c91c26247a724bc9954ef1c59e))
* **api:** api update ([daa74ec](https://github.com/Finch-API/finch-api-kotlin/commit/daa74ec575c45e93fcf046d6d5a0793306a9dfd1))
* **api:** manual updates ([7d9ea64](https://github.com/Finch-API/finch-api-kotlin/commit/7d9ea64ef7397e88731c28dd1fdefb678a4a0974))
* **client:** improve logging ([5807a19](https://github.com/Finch-API/finch-api-kotlin/commit/5807a19bcadfd042d7576642e622a9f0c7a38e5c))
* **client:** more robust error parsing ([d8a4f7f](https://github.com/Finch-API/finch-api-kotlin/commit/d8a4f7fa40a0528a5ea4ee9f58f58c31df42d8e2))
* **client:** support proxy authentication ([8319ffe](https://github.com/Finch-API/finch-api-kotlin/commit/8319ffeaf852fef42e97029528618701e4db7a0d))
* support setting headers via env ([408296c](https://github.com/Finch-API/finch-api-kotlin/commit/408296c2c52902bf1cbf98fb083e164301e6555e))


### Bug Fixes

* restore SecurityOptions.kt referenced by ClientOptions.securityHeaders ([ddebddb](https://github.com/Finch-API/finch-api-kotlin/commit/ddebddbf24a7c9dd108c60e85cf5089654f25007))


### Performance Improvements

* **client:** create one json mapper ([d4ebc8d](https://github.com/Finch-API/finch-api-kotlin/commit/d4ebc8d84e40457b0110922479957a8df231c083))


### Chores

* clean up custom code ([77494f4](https://github.com/Finch-API/finch-api-kotlin/commit/77494f41add0f7ea1f02419faf4c3efdb40d08b9))
* **internal:** codegen related update ([95796d3](https://github.com/Finch-API/finch-api-kotlin/commit/95796d31c412bb7edb00b2bfd17869d77e6e5f97))
* **internal:** codegen related update ([31cb838](https://github.com/Finch-API/finch-api-kotlin/commit/31cb838300ab36e645178a52b0eff3365d1f1853))
* **internal:** codegen related update ([a28b92c](https://github.com/Finch-API/finch-api-kotlin/commit/a28b92c515f5b916d9ed66d29f2d90455c7c1b57))
* **internal:** codegen related update ([5d33b36](https://github.com/Finch-API/finch-api-kotlin/commit/5d33b36689e4a717f06d7801158887ed3e206019))
* redact api-key headers in debug logs ([087aaa3](https://github.com/Finch-API/finch-api-kotlin/commit/087aaa33dec17b7e82be861d1642c91554c38d8e))
* remove duplicated dokka setup ([bc065c6](https://github.com/Finch-API/finch-api-kotlin/commit/bc065c602f93d047c1866431c8d616e12724b5c6))
* update version in release manifest ([84c0231](https://github.com/Finch-API/finch-api-kotlin/commit/84c02313aab25f7074df39d714432ffce070ac77))


### Documentation

* clarify forwards compat behavior ([9425d5a](https://github.com/Finch-API/finch-api-kotlin/commit/9425d5aa40f6ce623858e030a3fbffd6ae8d720a))

## 8.4.0 (2025-08-25)

Full Changelog: [v8.3.2...v8.4.0](https://github.com/Finch-API/finch-api-kotlin/compare/v8.3.2...v8.4.0)

### Features

* **api:** api update ([d0b7175](https://github.com/Finch-API/finch-api-kotlin/commit/d0b717598ecd99a65825a0367226ff22bc68ee6d))
* **api:** api update ([6c11d70](https://github.com/Finch-API/finch-api-kotlin/commit/6c11d70810e0b0595b9995041eeca3685f95b74b))


### Bug Fixes

* fix casing issue ([c8af23d](https://github.com/Finch-API/finch-api-kotlin/commit/c8af23deb1c8f469443b2cf98ac198a2282b3eca))
* update singularization rules ([25e2159](https://github.com/Finch-API/finch-api-kotlin/commit/25e2159015fc5faa09fcc2ca3de6bb83835e5e3d))


### Chores

* **ci:** reduce log noise ([5ae43e7](https://github.com/Finch-API/finch-api-kotlin/commit/5ae43e7d1f7e9113c0a22fb96ed17443d1f00bb8))
* remove memory upper bound from publishing step ([f30e163](https://github.com/Finch-API/finch-api-kotlin/commit/f30e1630b51737f8724ebfa46a2edcf4e217dca1))

## 8.3.2 (2025-08-20)

Full Changelog: [v8.3.1...v8.3.2](https://github.com/Finch-API/finch-api-kotlin/compare/v8.3.1...v8.3.2)

### Chores

* **client:** refactor closing / shutdown ([b8eab02](https://github.com/Finch-API/finch-api-kotlin/commit/b8eab023ed3e81a9c16de1205f2e8075c4f0cb40))
* **internal:** support running ktfmt directly ([192c9eb](https://github.com/Finch-API/finch-api-kotlin/commit/192c9ebb042f49b7294d0c706049827ed30c2dae))

## 8.3.1 (2025-08-14)

Full Changelog: [v8.3.0...v8.3.1](https://github.com/Finch-API/finch-api-kotlin/compare/v8.3.0...v8.3.1)

### Chores

* **ci:** add build job ([c08bb8c](https://github.com/Finch-API/finch-api-kotlin/commit/c08bb8c5838182c765604e1ab8ba41974adec306))

## 8.3.0 (2025-08-14)

Full Changelog: [v8.2.0...v8.3.0](https://github.com/Finch-API/finch-api-kotlin/compare/v8.2.0...v8.3.0)

### Features

* add retryable exception ([0f6d433](https://github.com/Finch-API/finch-api-kotlin/commit/0f6d4335fade7d706c4fafe08340f700c17b2118))
* **api:** api update ([d4ff788](https://github.com/Finch-API/finch-api-kotlin/commit/d4ff7884dff935b7fa1d7790a586bdf37d8e107e))
* **api:** api update ([37a8f17](https://github.com/Finch-API/finch-api-kotlin/commit/37a8f17b8925533adc450cc56d8e305bc2eda37f))
* **client:** ensure compat with proguard ([7af3cea](https://github.com/Finch-API/finch-api-kotlin/commit/7af3ceaeb3961db59e0a3f410c2807bfa6159337))


### Bug Fixes

* **client:** prioritise bearer auth ([9de87f4](https://github.com/Finch-API/finch-api-kotlin/commit/9de87f4b8066256e0c0ef4a47e3e33f2cadb03a5))
* **client:** r8 support ([ac95a29](https://github.com/Finch-API/finch-api-kotlin/commit/ac95a29abc6d38617c6fe6e30a1efa0ab9bbd454))


### Performance Improvements

* **internal:** make formatting faster ([9db450d](https://github.com/Finch-API/finch-api-kotlin/commit/9db450dc4f2b02d5be10c04b8ceccf1e457cc531))


### Chores

* **example:** fix run example comment ([1fbe1b0](https://github.com/Finch-API/finch-api-kotlin/commit/1fbe1b0912c2ec96c3c6ac1d80809cb9a923d0f5))
* increase max gradle JVM heap to 8GB ([8d5bb32](https://github.com/Finch-API/finch-api-kotlin/commit/8d5bb32cd8950ad3153d2ca5eeebc6a0719b47ab))
* **internal:** add lock helper ([43d6b8b](https://github.com/Finch-API/finch-api-kotlin/commit/43d6b8b8d5b7c5b4eba40f2a45fb2fdb08282490))
* **internal:** bump ci test timeout ([35d4514](https://github.com/Finch-API/finch-api-kotlin/commit/35d451499dc02b43a102bec24fa3a0192ac8f2f8))
* **internal:** dynamically determine included projects ([c7d6b27](https://github.com/Finch-API/finch-api-kotlin/commit/c7d6b276e8052997f70a7df44f5bcf5ed71852a5))
* **internal:** format identity methods ([08c4bb6](https://github.com/Finch-API/finch-api-kotlin/commit/08c4bb6775b65afed4439e66b74c6fa176f897fa))
* **internal:** reduce proguard ci logging ([a3e2d8a](https://github.com/Finch-API/finch-api-kotlin/commit/a3e2d8a82c57a18ec6cf413d258da8ebf8b438b4))
* **internal:** support passing arguments to test script ([6aed2e6](https://github.com/Finch-API/finch-api-kotlin/commit/6aed2e6597f4ae79220c0e9142996d3204440e39))
* **internal:** update comment in script ([05cbd35](https://github.com/Finch-API/finch-api-kotlin/commit/05cbd35aa9b543265f81c45f6b02829eda3c66df))
* update @stainless-api/prism-cli to v5.15.0 ([17b9452](https://github.com/Finch-API/finch-api-kotlin/commit/17b9452503346c8d1ae65b6ccbdba8e99200e229))

## 8.2.0 (2025-07-24)

Full Changelog: [v8.1.3...v8.2.0](https://github.com/Finch-API/finch-api-kotlin/compare/v8.1.3...v8.2.0)

### Features

* **api:** api update ([c3964b9](https://github.com/Finch-API/finch-api-kotlin/commit/c3964b92761b8b843a1a7fd72fd5796a5d610ecb))
* **api:** api update ([607fd89](https://github.com/Finch-API/finch-api-kotlin/commit/607fd893073cb68c18214b3c312d726248d33c7d))
* **client:** add `{QueryParams,Headers}#put(String, JsonValue)` methods ([e6d5911](https://github.com/Finch-API/finch-api-kotlin/commit/e6d5911eb4dce61dc9ba49922314e2be161b3b0b))
* **client:** add https config options ([11235d5](https://github.com/Finch-API/finch-api-kotlin/commit/11235d5be3175a5c2a9e90faf14e8ec1112ccea4))
* **client:** allow configuring env via system properties ([c75baad](https://github.com/Finch-API/finch-api-kotlin/commit/c75baad47d61cfb08752d30931e4dbcf61e60002))


### Bug Fixes

* **client:** accidental mutability of some classes ([17b0489](https://github.com/Finch-API/finch-api-kotlin/commit/17b0489826e4cfba96d9911794e22a39d1c9c798))
* **client:** ensure error handling always occurs ([795c474](https://github.com/Finch-API/finch-api-kotlin/commit/795c47489a95f863e02864419eff794494e03f11))


### Chores

* **ci:** bump `actions/setup-java` to v4 ([28e6941](https://github.com/Finch-API/finch-api-kotlin/commit/28e6941fab303899e8a3c554713c25311bf80405))
* fix conflict ([f80fa68](https://github.com/Finch-API/finch-api-kotlin/commit/f80fa68a5c2bd2a71c556afa2b74c987f008e948))
* **internal:** allow running specific example from cli ([a33f0f0](https://github.com/Finch-API/finch-api-kotlin/commit/a33f0f05ab7a4456b43b30499bd23373aedd6af6))
* **internal:** refactor delegating from client to options ([3e74485](https://github.com/Finch-API/finch-api-kotlin/commit/3e744859f36e3e5d9ce0cf87408b6120e5466cd3))
* **internal:** remove unnecessary `[...]` in `[@see](https://github.com/see)` ([971edb6](https://github.com/Finch-API/finch-api-kotlin/commit/971edb65640ff0095b6ad22ede8d944fa04bd5d9))


### Documentation

* fix missing readme comment ([7112470](https://github.com/Finch-API/finch-api-kotlin/commit/711247011d28f7f3a61326481ed2f921ebc2a774))
* more code comments ([24b82e1](https://github.com/Finch-API/finch-api-kotlin/commit/24b82e1a2f7734284fce319d09dce43276a94393))

## 8.1.3 (2025-07-08)

Full Changelog: [v8.1.2...v8.1.3](https://github.com/Finch-API/finch-api-kotlin/compare/v8.1.2...v8.1.3)

### Chores

* **ci:** ensure docs generation always succeeds ([db78ce8](https://github.com/Finch-API/finch-api-kotlin/commit/db78ce8a44642a0eea70253c6981d87c1a2927a6))

## 8.1.2 (2025-06-30)

Full Changelog: [v8.1.1...v8.1.2](https://github.com/Finch-API/finch-api-kotlin/compare/v8.1.1...v8.1.2)

### Refactors

* **internal:** minor `ClientOptionsTest` change ([7f3b439](https://github.com/Finch-API/finch-api-kotlin/commit/7f3b4396bb59bfb9f0c9e892f066fb35ac0b7aa4))

## 8.1.1 (2025-06-29)

Full Changelog: [v8.1.0...v8.1.1](https://github.com/Finch-API/finch-api-kotlin/compare/v8.1.0...v8.1.1)

### Bug Fixes

* **ci:** release-doctor — report correct token name ([d46d872](https://github.com/Finch-API/finch-api-kotlin/commit/d46d8726fdb628afe772744daf510221f4d9a40f))
* **client:** don't close client on `withOptions` usage when original is gc'd ([217016b](https://github.com/Finch-API/finch-api-kotlin/commit/217016be8b0f3a5bcfecfad24b2c13763280d504))


### Chores

* **ci:** only run for pushes and fork pull requests ([866dc37](https://github.com/Finch-API/finch-api-kotlin/commit/866dc3727285eb2d064165503cd2a06ab188ebd5))

## 8.1.0 (2025-06-23)

Full Changelog: [v8.0.0...v8.1.0](https://github.com/Finch-API/finch-api-kotlin/compare/v8.0.0...v8.1.0)

### Features

* **api:** api update ([9d365bc](https://github.com/Finch-API/finch-api-kotlin/commit/9d365bc4480dc94fad6c282107a3b1f7df57fce1))
* **api:** api update ([204587b](https://github.com/Finch-API/finch-api-kotlin/commit/204587b3be0e4abfab6984efed7b7448c4b5e3e3))
* **api:** api update ([0ae4425](https://github.com/Finch-API/finch-api-kotlin/commit/0ae4425d9f98222ed3781882abb59c1b5aad429f))
* **api:** api update ([dbba337](https://github.com/Finch-API/finch-api-kotlin/commit/dbba33776e9901d6a32ae6105123d7d374fc86a5))
* **client:** add a `withOptions` method ([97e1024](https://github.com/Finch-API/finch-api-kotlin/commit/97e102429b3752f9770a51cc63c856cba8b8fa99))
* **client:** implement per-endpoint base URL support ([8faed0d](https://github.com/Finch-API/finch-api-kotlin/commit/8faed0dda5675a87ed8a842278ee6b8fc9246974))


### Bug Fixes

* **client:** `hasNextPage` impl for some classes ([25a3686](https://github.com/Finch-API/finch-api-kotlin/commit/25a3686c7f9bffbf70d9b3ead26d2e94955b0386))
* **client:** bump max requests per host to max requests (5 -&gt; 64) ([799a330](https://github.com/Finch-API/finch-api-kotlin/commit/799a3307d49d902d9b4ded7dcbafb2c89eaf9c68))
* **client:** fix PayStatementResponse body ([302e912](https://github.com/Finch-API/finch-api-kotlin/commit/302e91262b61e786b0c9adebece4a8574a6e2819))
* **client:** missing base URL ([51d4201](https://github.com/Finch-API/finch-api-kotlin/commit/51d4201319b9449e7c866a1a9ce660889ecbbb1f))
* **client:** update pagination ([0a73daf](https://github.com/Finch-API/finch-api-kotlin/commit/0a73daf9e43930ef4d266b8ba03e056dc5c36334))


### Chores

* **ci:** enable for pull requests ([658e149](https://github.com/Finch-API/finch-api-kotlin/commit/658e1492e4c5053fbaa390dac1f10a1b9626b589))
* **docs:** grammar improvements ([32214e4](https://github.com/Finch-API/finch-api-kotlin/commit/32214e4a282fa1745f194b636f020df4c64c30a6))
* **tests:** skip endpoints with basic auth ([96137dc](https://github.com/Finch-API/finch-api-kotlin/commit/96137dc91931245bd43f734f4dcfe4a44b6e2932))

## 8.0.0 (2025-05-16)

Full Changelog: [v7.1.0...v8.0.0](https://github.com/Finch-API/finch-api-kotlin/compare/v7.1.0...v8.0.0)

### ⚠ BREAKING CHANGES

* **Migration:** - If you were referencing the `AutoPager` class on a specific `*Page` or `*PageAsync` type, then you should instead reference the shared `AutoPager` and `AutoPagerAsync` types, under the `core` package
    - If you were referencing `getNextPage` or `getNextPageParams`:
       - Swap to `nextPage()` and `nextPageParams()`
       - Note that these both now return non-nullable types (use `hasNextPage()` before calling these, since they will throw if it's impossible to get another page)
* **Migration:** Builder methods that previously accepted a single possible value no longer need to be called.
* **Migration:** 1. Builder methods that used to take `contentType` and `filename` as positional parameters after the main argument now no longer do. To set a custom `contentType` or `filename`, pass `MultipartField`, which can be constructed via `MultipartField.builder()`. 2. It's unlikely you were referencing it, but `MultipartFormValue` is now called `MultipartField` if you were.
* **client:** better union variant method and variable names ([#339](https://github.com/Finch-API/finch-api-kotlin/issues/339))
* **client:** **Migration:** Some of the `WebhookEvent` class's method names have been shortened. To migrate, replace usages of the long method names with the shorter ones. For example:
    - `WebhookEvent.ofCompanyEvent(...)` becomes `WebhookEvent.ofCompany(...)`
    - `webhookEvent.isCompanyEvent()` becomes `webhookEvent.isCompany()`
    - `webhookEvent.asCompanyEvent()` becomes `webhookEvent.asCompany()`
    - etc.
* **client:** switch query params objects to use `QueryParams` ([#302](https://github.com/Finch-API/finch-api-kotlin/issues/302))
* **client:** **Migration:** If you were accessing `_additionalProperties()` on a query params object, then previously it returned `Map<String, List<String>>`. Now it returns a dedicated `QueryParams` object. The `QueryParams` class is better suited for mapping a key to multiple values and has similar methods to `Map`.
* **client:** numeric enum member type ([#283](https://github.com/Finch-API/finch-api-kotlin/issues/283))
* **api:** authentication method type is an enum, not a plain string ([#190](https://github.com/Finch-API/finch-api-kotlin/issues/190))
* **api:** **Migration:** `AuthenticationMethod.type` was incorrectly defined as a string. Instead the API defines it as a string enum with values `assisted, credential, api_token, api_credential, oauth`

### release

* 5.0.0 ([#395](https://github.com/Finch-API/finch-api-kotlin/issues/395)) ([e957b63](https://github.com/Finch-API/finch-api-kotlin/commit/e957b63e5ee6bb8ac40dcd72bd2e90cf83dd54b3))
* 6.0.0 ([#470](https://github.com/Finch-API/finch-api-kotlin/issues/470)) ([5529845](https://github.com/Finch-API/finch-api-kotlin/commit/552984553c87c62e745860c9e9a531faac3bf8f7))
* 7.0.0 ([#471](https://github.com/Finch-API/finch-api-kotlin/issues/471)) ([c30f82b](https://github.com/Finch-API/finch-api-kotlin/commit/c30f82bd5528c7ebaa6e3d8531cc29b60bbb0233))


### Features

* add HttpRequestBody.contentLength() ([#112](https://github.com/Finch-API/finch-api-kotlin/issues/112)) ([c741ff7](https://github.com/Finch-API/finch-api-kotlin/commit/c741ff7cb88f18d918f765c3de7d265216255d1e))
* **api:** add 'payment frequencies' and 'pay group ids' to payment model ([#196](https://github.com/Finch-API/finch-api-kotlin/issues/196)) ([8dc6c5b](https://github.com/Finch-API/finch-api-kotlin/commit/8dc6c5bd9ea07b35b9ef6fa9df8d7c5a857c8c1b))
* **api:** api update ([75acdd5](https://github.com/Finch-API/finch-api-kotlin/commit/75acdd5d881f403319ac7d521197020d920746ca))
* **api:** api update ([#243](https://github.com/Finch-API/finch-api-kotlin/issues/243)) ([dc95bd3](https://github.com/Finch-API/finch-api-kotlin/commit/dc95bd3af9b300ede844880585cd4341e81ee36c))
* **api:** api update ([#246](https://github.com/Finch-API/finch-api-kotlin/issues/246)) ([ed4eae1](https://github.com/Finch-API/finch-api-kotlin/commit/ed4eae174f1304384b0352f04dbbb0299cc29a58))
* **api:** api update ([#248](https://github.com/Finch-API/finch-api-kotlin/issues/248)) ([2d97084](https://github.com/Finch-API/finch-api-kotlin/commit/2d97084246b1aacac3e9de35c1e0190e057ecd66))
* **api:** api update ([#250](https://github.com/Finch-API/finch-api-kotlin/issues/250)) ([9e1cbea](https://github.com/Finch-API/finch-api-kotlin/commit/9e1cbea6f5b243300df508cc9dd8294ef74d5d4d))
* **api:** api update ([#255](https://github.com/Finch-API/finch-api-kotlin/issues/255)) ([6312545](https://github.com/Finch-API/finch-api-kotlin/commit/63125458b5a166f7c62a546925c0d38d5a322488))
* **api:** api update ([#265](https://github.com/Finch-API/finch-api-kotlin/issues/265)) ([ab8c40c](https://github.com/Finch-API/finch-api-kotlin/commit/ab8c40c1813bf828295cdc40295abb755a29103b))
* **api:** api update ([#277](https://github.com/Finch-API/finch-api-kotlin/issues/277)) ([fc22795](https://github.com/Finch-API/finch-api-kotlin/commit/fc227953595b03e6006a8a1dc08a271bf5fe9bb4))
* **api:** api update ([#281](https://github.com/Finch-API/finch-api-kotlin/issues/281)) ([dba98f2](https://github.com/Finch-API/finch-api-kotlin/commit/dba98f2706da7ad48d1e30bb888d436041feb2a5))
* **api:** api update ([#282](https://github.com/Finch-API/finch-api-kotlin/issues/282)) ([4ac87f6](https://github.com/Finch-API/finch-api-kotlin/commit/4ac87f635d1630b2aa2ca879b03c29a237ffbcba))
* **api:** api update ([#291](https://github.com/Finch-API/finch-api-kotlin/issues/291)) ([53fbdc9](https://github.com/Finch-API/finch-api-kotlin/commit/53fbdc90b4c0c76dcd5ba3e81ea0e412866c0bac))
* **api:** api update ([#295](https://github.com/Finch-API/finch-api-kotlin/issues/295)) ([2f872ec](https://github.com/Finch-API/finch-api-kotlin/commit/2f872ecdaf885a9a6109d7a321fa577d46d5df12))
* **api:** api update ([#323](https://github.com/Finch-API/finch-api-kotlin/issues/323)) ([a884aae](https://github.com/Finch-API/finch-api-kotlin/commit/a884aaee693e295df02bc038f04d3b1877536743))
* **api:** api update ([#347](https://github.com/Finch-API/finch-api-kotlin/issues/347)) ([eeb1002](https://github.com/Finch-API/finch-api-kotlin/commit/eeb1002e9f2b9a2661f78245cacd7c4b7b00e136))
* **api:** api update ([#355](https://github.com/Finch-API/finch-api-kotlin/issues/355)) ([d1fa43d](https://github.com/Finch-API/finch-api-kotlin/commit/d1fa43d02b89286992d9981aebc90fb0432d866e))
* **api:** api update ([#356](https://github.com/Finch-API/finch-api-kotlin/issues/356)) ([15c6d77](https://github.com/Finch-API/finch-api-kotlin/commit/15c6d7731b9c13ea5d25d1ed4760438779c322b2))
* **api:** api update ([#383](https://github.com/Finch-API/finch-api-kotlin/issues/383)) ([c7e6a3f](https://github.com/Finch-API/finch-api-kotlin/commit/c7e6a3f1a78bf64329e59c21847f1d82b8526836))
* **api:** api update ([#391](https://github.com/Finch-API/finch-api-kotlin/issues/391)) ([b7f0967](https://github.com/Finch-API/finch-api-kotlin/commit/b7f0967df2e6455187df599cad0990626bdcf4be))
* **api:** create access token reads client opts if not provided ([#83](https://github.com/Finch-API/finch-api-kotlin/issues/83)) ([df44587](https://github.com/Finch-API/finch-api-kotlin/commit/df445878ef13c05f3c8bb9e967fbc3d7116a7396))
* **api:** create new sandbox job ([#88](https://github.com/Finch-API/finch-api-kotlin/issues/88)) ([81d9ccf](https://github.com/Finch-API/finch-api-kotlin/commit/81d9ccf786ee811d774d2aecd299c553edcc6f22))
* **api:** make redirect_uri optional ([#103](https://github.com/Finch-API/finch-api-kotlin/issues/103)) ([2132099](https://github.com/Finch-API/finch-api-kotlin/commit/2132099bb8cf84d7f1d2000ef1964a352aaecec7))
* **api:** manual updates ([#236](https://github.com/Finch-API/finch-api-kotlin/issues/236)) ([bbf768c](https://github.com/Finch-API/finch-api-kotlin/commit/bbf768c0618c2845ffd0701e6ae015a83ce475e4))
* **api:** manual updates ([#237](https://github.com/Finch-API/finch-api-kotlin/issues/237)) ([9a91c3d](https://github.com/Finch-API/finch-api-kotlin/commit/9a91c3d373e45eaee2b4a8102bdf44b63a796ee9))
* **api:** manual updates ([#312](https://github.com/Finch-API/finch-api-kotlin/issues/312)) ([decde94](https://github.com/Finch-API/finch-api-kotlin/commit/decde948495b54ce662def1b1cec4991526d74f1))
* **api:** OpenAPI spec update via Stainless API ([#223](https://github.com/Finch-API/finch-api-kotlin/issues/223)) ([fb38112](https://github.com/Finch-API/finch-api-kotlin/commit/fb38112abcf76a80039b0b2ff50a7e0a45900e86))
* **api:** OpenAPI spec update via Stainless API ([#226](https://github.com/Finch-API/finch-api-kotlin/issues/226)) ([f31e204](https://github.com/Finch-API/finch-api-kotlin/commit/f31e204aa3ed93170df9bb92a50d3b7a056ff810))
* **api:** OpenAPI spec update via Stainless API ([#232](https://github.com/Finch-API/finch-api-kotlin/issues/232)) ([0c5b515](https://github.com/Finch-API/finch-api-kotlin/commit/0c5b515e6d2ea58a786ec2710277af11e5e1d282))
* **api:** remove deprecated `deduction` from docstring ([#104](https://github.com/Finch-API/finch-api-kotlin/issues/104)) ([da6d4a9](https://github.com/Finch-API/finch-api-kotlin/commit/da6d4a97bc1e93a84818722656312b9ac0977596))
* **api:** update via SDK Studio ([#212](https://github.com/Finch-API/finch-api-kotlin/issues/212)) ([0d464d7](https://github.com/Finch-API/finch-api-kotlin/commit/0d464d7c67cb3f2c4fd898c1234f0552cb006abb))
* **api:** updates ([cca9239](https://github.com/Finch-API/finch-api-kotlin/commit/cca923925b34f2ecde5f24a287e421112847a332))
* **api:** updates ([#126](https://github.com/Finch-API/finch-api-kotlin/issues/126)) ([b934516](https://github.com/Finch-API/finch-api-kotlin/commit/b934516d0cbb403c3ff63df6dcd0a6e508678210))
* **api:** updates ([#131](https://github.com/Finch-API/finch-api-kotlin/issues/131)) ([f232669](https://github.com/Finch-API/finch-api-kotlin/commit/f2326693fa7a272b5f551f439989f9c9da1e314f))
* **api:** updates ([#165](https://github.com/Finch-API/finch-api-kotlin/issues/165)) ([c59b69b](https://github.com/Finch-API/finch-api-kotlin/commit/c59b69ba9668dc2dcee9226d03fcb82722223014))
* **client:** add `_queryParams` and `_headers` methods ([#348](https://github.com/Finch-API/finch-api-kotlin/issues/348)) ([3a1ac70](https://github.com/Finch-API/finch-api-kotlin/commit/3a1ac7011a63a3c18299bfdad97e837dabb5aedc))
* **client:** add `close` method ([#341](https://github.com/Finch-API/finch-api-kotlin/issues/341)) ([19f537d](https://github.com/Finch-API/finch-api-kotlin/commit/19f537db2c2f2759806e03285ff967f8ee9ac410))
* **client:** add support for `putQueryParam` on `ClientOptions` ([#171](https://github.com/Finch-API/finch-api-kotlin/issues/171)) ([1a628cd](https://github.com/Finch-API/finch-api-kotlin/commit/1a628cd2ead9dcadb5a1dcdcee02f8e18aa25c9f))
* **client:** add support for top-level array body params ([#120](https://github.com/Finch-API/finch-api-kotlin/issues/120)) ([b7bc82f](https://github.com/Finch-API/finch-api-kotlin/commit/b7bc82f7d752398817a3b3be96acd0a7948daee7))
* **client:** add various convenience setters to models ([#319](https://github.com/Finch-API/finch-api-kotlin/issues/319)) ([dcee87c](https://github.com/Finch-API/finch-api-kotlin/commit/dcee87ce9f51d1830cd04c76497dd0219c54c6c3))
* **client:** added structured fields to errors ([#231](https://github.com/Finch-API/finch-api-kotlin/issues/231)) ([21c3902](https://github.com/Finch-API/finch-api-kotlin/commit/21c3902b80346df4d59f7fb203790ddf2fb2cb29))
* **client:** allow omitting params object when none required ([#384](https://github.com/Finch-API/finch-api-kotlin/issues/384)) ([88562d6](https://github.com/Finch-API/finch-api-kotlin/commit/88562d622264a4de7359a50eb90871df32a800d8))
* **client:** allow setting arbitrary JSON for top-level body params ([dcee87c](https://github.com/Finch-API/finch-api-kotlin/commit/dcee87ce9f51d1830cd04c76497dd0219c54c6c3))
* **client:** better union variant method and variable names ([#339](https://github.com/Finch-API/finch-api-kotlin/issues/339)) ([56124a9](https://github.com/Finch-API/finch-api-kotlin/commit/56124a94867cc524b2f1583fd58528c4635c1c71))
* **client:** deprecate getAccessToken in favor of client.accessTokens().create() ([#204](https://github.com/Finch-API/finch-api-kotlin/issues/204)) ([8a20af8](https://github.com/Finch-API/finch-api-kotlin/commit/8a20af898090b142b23b87030f51113b2986aabd))
* **client:** expose getters for `JsonField` of body params ([dcee87c](https://github.com/Finch-API/finch-api-kotlin/commit/dcee87ce9f51d1830cd04c76497dd0219c54c6c3))
* **client:** implement support for multipart/form-data body requests ([#129](https://github.com/Finch-API/finch-api-kotlin/issues/129)) ([0d2fca4](https://github.com/Finch-API/finch-api-kotlin/commit/0d2fca4b99d870b3ee4aa5f935792b96ff013b57))
* **client:** improve binary return values ([#202](https://github.com/Finch-API/finch-api-kotlin/issues/202)) ([692d38c](https://github.com/Finch-API/finch-api-kotlin/commit/692d38cd00fa4e3ccce4f2331fdb6787e5daf2e3))
* **client:** send client-side timeout headers ([#357](https://github.com/Finch-API/finch-api-kotlin/issues/357)) ([7e82da5](https://github.com/Finch-API/finch-api-kotlin/commit/7e82da51422077f2302fde8876fe53926a47bf5f))
* **client:** support `JsonField#asX()` for known values ([#372](https://github.com/Finch-API/finch-api-kotlin/issues/372)) ([ffd531b](https://github.com/Finch-API/finch-api-kotlin/commit/ffd531b77b4a56c55f5755326cff7a29e5bc968b))
* **client:** update enum `asX` methods ([#371](https://github.com/Finch-API/finch-api-kotlin/issues/371)) ([d55148a](https://github.com/Finch-API/finch-api-kotlin/commit/d55148afae12c66790b392caddef81993841e55b))
* derive gpg release key's id via gpg itself ([#276](https://github.com/Finch-API/finch-api-kotlin/issues/276)) ([ca9ffc4](https://github.com/Finch-API/finch-api-kotlin/commit/ca9ffc476935abb3452606915aa0d97f4b4a6989))
* propagate resource description field from stainless config to SDK docs ([#150](https://github.com/Finch-API/finch-api-kotlin/issues/150)) ([6cfe3a3](https://github.com/Finch-API/finch-api-kotlin/commit/6cfe3a35e8892949d073561022076bcbe8048626))


### Bug Fixes

* **api:** add missing `@MustBeClosed` annotations ([#358](https://github.com/Finch-API/finch-api-kotlin/issues/358)) ([c17cde0](https://github.com/Finch-API/finch-api-kotlin/commit/c17cde07a48f647cd75feb6934c3184732eea56f))
* **api:** authentication method type is an enum, not a plain string ([#190](https://github.com/Finch-API/finch-api-kotlin/issues/190)) ([4622383](https://github.com/Finch-API/finch-api-kotlin/commit/46223831f86190500fb04e5e87615131c6baf1d0))
* **api:** correct authentication methods type ([#155](https://github.com/Finch-API/finch-api-kotlin/issues/155)) ([ed98e5f](https://github.com/Finch-API/finch-api-kotlin/commit/ed98e5f114c1b88baa942f23ca7f46e47da810e5))
* **api:** fix authentication_type enum ([#76](https://github.com/Finch-API/finch-api-kotlin/issues/76)) ([770fdfa](https://github.com/Finch-API/finch-api-kotlin/commit/770fdfa2373794fb112e3268adccf3965249daf4))
* **api:** mark redirect_uri as optional for getAccessToken helper ([#195](https://github.com/Finch-API/finch-api-kotlin/issues/195)) ([7c6b267](https://github.com/Finch-API/finch-api-kotlin/commit/7c6b26714778d1b94bc5f5fab1e38c3600fd19ed))
* **api:** remove unused fields ([#182](https://github.com/Finch-API/finch-api-kotlin/issues/182)) ([b66eb6f](https://github.com/Finch-API/finch-api-kotlin/commit/b66eb6f4aa764ccb7467e7cdc7d92f3582e096c3))
* **api:** switch `CompletableFuture&lt;Void&gt;` to `CompletableFuture<Void?>` ([c17cde0](https://github.com/Finch-API/finch-api-kotlin/commit/c17cde07a48f647cd75feb6934c3184732eea56f))
* **api:** update `employer_size` parameter to `employee_size` ([#78](https://github.com/Finch-API/finch-api-kotlin/issues/78)) ([33fc617](https://github.com/Finch-API/finch-api-kotlin/commit/33fc617f8af0d87d7f9d08d7b9d3b336f9207af4))
* **client:** add missing API fields to GetAccessTokenResponse ([a0aa099](https://github.com/Finch-API/finch-api-kotlin/commit/a0aa09908e2dcf507963b459f7f364d2d2515272))
* **client:** add missing validation calls on response ([c17cde0](https://github.com/Finch-API/finch-api-kotlin/commit/c17cde07a48f647cd75feb6934c3184732eea56f))
* **client:** allow passing null for nullable fields where missing ([#310](https://github.com/Finch-API/finch-api-kotlin/issues/310)) ([a939943](https://github.com/Finch-API/finch-api-kotlin/commit/a939943c66c3cfc3ac0c91c7908d80d545280926))
* **client:** always provide a body for `PATCH` methods ([c17cde0](https://github.com/Finch-API/finch-api-kotlin/commit/c17cde07a48f647cd75feb6934c3184732eea56f))
* **client:** compiler errors ([#351](https://github.com/Finch-API/finch-api-kotlin/issues/351)) ([05cc8d7](https://github.com/Finch-API/finch-api-kotlin/commit/05cc8d7bff14919ea10767fdd28bb9b5698bc119))
* **client:** consistently throw on omitting required fields ([dcee87c](https://github.com/Finch-API/finch-api-kotlin/commit/dcee87ce9f51d1830cd04c76497dd0219c54c6c3))
* **client:** convert `JsonField` containing list type to mutable in builder ([dcee87c](https://github.com/Finch-API/finch-api-kotlin/commit/dcee87ce9f51d1830cd04c76497dd0219c54c6c3))
* **client:** don't leak responses when retrying ([#352](https://github.com/Finch-API/finch-api-kotlin/issues/352)) ([d4d6dda](https://github.com/Finch-API/finch-api-kotlin/commit/d4d6dda0f66dd5cc11afec5cbcf885068fe9e6ce))
* **client:** GetAccessTokenResponse was incorrectly expecting property 'accessToken' instead of 'access_token' ([#198](https://github.com/Finch-API/finch-api-kotlin/issues/198)) ([0588041](https://github.com/Finch-API/finch-api-kotlin/commit/05880416dd176d95d1613d7106b9898d222af29f))
* **client:** make some classes and constructors non-public ([#345](https://github.com/Finch-API/finch-api-kotlin/issues/345)) ([904946d](https://github.com/Finch-API/finch-api-kotlin/commit/904946d7204ed7241ef77cacb0e3970a94e87220))
* **client:** mark some request bodies as optional ([#380](https://github.com/Finch-API/finch-api-kotlin/issues/380)) ([ca386c6](https://github.com/Finch-API/finch-api-kotlin/commit/ca386c68dcd48eeb1f28875242c23601302d3305))
* **client:** numeric enum member type ([#283](https://github.com/Finch-API/finch-api-kotlin/issues/283)) ([c9881cc](https://github.com/Finch-API/finch-api-kotlin/commit/c9881ccac5817cd7587ce989d54b9ef47548325e))
* handle nullable values inside of arrays ([#116](https://github.com/Finch-API/finch-api-kotlin/issues/116)) ([268c8a2](https://github.com/Finch-API/finch-api-kotlin/commit/268c8a2f9163bef56a15f4a785844d650997aeab))
* **internal:** escape characters for POM description in gradle publish ([#142](https://github.com/Finch-API/finch-api-kotlin/issues/142)) ([ac8c3e8](https://github.com/Finch-API/finch-api-kotlin/commit/ac8c3e887e23f462b39e907ee3cb4b8d32422b98))
* **pagination:** correct hasNextPage check ([#81](https://github.com/Finch-API/finch-api-kotlin/issues/81)) ([06ae02f](https://github.com/Finch-API/finch-api-kotlin/commit/06ae02fab91258561a010a3d53d79257b5b22bd2))
* remove reference to removed deps 'guava' ([312cde9](https://github.com/Finch-API/finch-api-kotlin/commit/312cde9d3b31cbada1fae9c6af970c90a2c3ebb7))
* rename pay groups endpoint ([#168](https://github.com/Finch-API/finch-api-kotlin/issues/168)) ([b1bcf14](https://github.com/Finch-API/finch-api-kotlin/commit/b1bcf1480cc31e12bc1fb478d99cf06fe28db328))
* undo accidental deletion ([#186](https://github.com/Finch-API/finch-api-kotlin/issues/186)) ([4e84484](https://github.com/Finch-API/finch-api-kotlin/commit/4e84484fda6b148f031328838a00fd7cb8520bf9))


### Chores

* 1.0.0 stable release ([#207](https://github.com/Finch-API/finch-api-kotlin/issues/207)) ([3dcaa09](https://github.com/Finch-API/finch-api-kotlin/commit/3dcaa09b38d418f120dcac809480c1dd48c443c5))
* add api.md ([#111](https://github.com/Finch-API/finch-api-kotlin/issues/111)) ([69db7bc](https://github.com/Finch-API/finch-api-kotlin/commit/69db7bc85c4235008cc78b60f10609fff358c670))
* add max retries to test ([#340](https://github.com/Finch-API/finch-api-kotlin/issues/340)) ([16dc789](https://github.com/Finch-API/finch-api-kotlin/commit/16dc7897e7c7b9fb6b79a73144f60b0e215ca2d1))
* **api:** improve descriptions ([#124](https://github.com/Finch-API/finch-api-kotlin/issues/124)) ([b81633a](https://github.com/Finch-API/finch-api-kotlin/commit/b81633a3a1a7029c6970fd22aedef111a44350df))
* **ci:** also run workflows for PRs targeting `next` ([#180](https://github.com/Finch-API/finch-api-kotlin/issues/180)) ([206fc1a](https://github.com/Finch-API/finch-api-kotlin/commit/206fc1a5376f1acdaf47e861980c4485140a337e))
* **ci:** bump prism mock server version ([#210](https://github.com/Finch-API/finch-api-kotlin/issues/210)) ([8c675c4](https://github.com/Finch-API/finch-api-kotlin/commit/8c675c47adfc2dcd3aca929353776b98a135a813))
* **ci:** limit release doctor target branches ([#191](https://github.com/Finch-API/finch-api-kotlin/issues/191)) ([2618418](https://github.com/Finch-API/finch-api-kotlin/commit/26184189f344865a7205d991189ef3b731a0c3a9))
* **ci:** run tests in CI ([#206](https://github.com/Finch-API/finch-api-kotlin/issues/206)) ([e9e7c57](https://github.com/Finch-API/finch-api-kotlin/commit/e9e7c576bb4a55000a640335a9a1252021fb265c))
* **ci:** update actions/setup-java action to v4 ([#97](https://github.com/Finch-API/finch-api-kotlin/issues/97)) ([551073a](https://github.com/Finch-API/finch-api-kotlin/commit/551073acb6da5c4c1cbf685fbbff6988f7db2446))
* **ci:** update gradle actions to v4 ([#376](https://github.com/Finch-API/finch-api-kotlin/issues/376)) ([8056d9b](https://github.com/Finch-API/finch-api-kotlin/commit/8056d9b54e596d7741af877b9fb959bf22c62ec0))
* **ci:** validate Gradle wrapper ([#134](https://github.com/Finch-API/finch-api-kotlin/issues/134)) ([8979a53](https://github.com/Finch-API/finch-api-kotlin/commit/8979a534190ebfed8a634d2a4941381134e4381e))
* **client:** remove checked exception related code ([#378](https://github.com/Finch-API/finch-api-kotlin/issues/378)) ([83d3125](https://github.com/Finch-API/finch-api-kotlin/commit/83d3125d720597df1a67fabb2b44a7f03191e724))
* **client:** use deep identity methods for primitive array types ([#386](https://github.com/Finch-API/finch-api-kotlin/issues/386)) ([8694bad](https://github.com/Finch-API/finch-api-kotlin/commit/8694bade74e81e6ecf4a7803fd9136f785172117))
* consistent string literal escaping ([#221](https://github.com/Finch-API/finch-api-kotlin/issues/221)) ([e057353](https://github.com/Finch-API/finch-api-kotlin/commit/e0573531aee1163a1057e3218b9579aabf8f83a4))
* **deps:** update jackson to v2.14.3 ([#118](https://github.com/Finch-API/finch-api-kotlin/issues/118)) ([b76e15d](https://github.com/Finch-API/finch-api-kotlin/commit/b76e15d4a9c3cbe55e8951009e2c6c3819f5047c))
* **deps:** update junit5 to v5.9.3 ([#122](https://github.com/Finch-API/finch-api-kotlin/issues/122)) ([12a8f58](https://github.com/Finch-API/finch-api-kotlin/commit/12a8f58130aae6b6b920ebfb3e05c5fd8a97bf95))
* **deps:** update kotlin-gradle-plugin to v1.9.23 ([#121](https://github.com/Finch-API/finch-api-kotlin/issues/121)) ([79abafc](https://github.com/Finch-API/finch-api-kotlin/commit/79abafcef52afbdec174150a380e04d22e06010b))
* **deps:** update kotlinx-coroutines-core to v1.8.0 ([#123](https://github.com/Finch-API/finch-api-kotlin/issues/123)) ([ee3cb36](https://github.com/Finch-API/finch-api-kotlin/commit/ee3cb36dfb896dadf39dc0bfd297ac92d2ea53d9))
* **docs:** add example project ([#299](https://github.com/Finch-API/finch-api-kotlin/issues/299)) ([c04067a](https://github.com/Finch-API/finch-api-kotlin/commit/c04067a4ebb173703a5cb7f9945d06fb164c82f7))
* **docs:** add faq to readme ([#379](https://github.com/Finch-API/finch-api-kotlin/issues/379)) ([9b4e601](https://github.com/Finch-API/finch-api-kotlin/commit/9b4e601786622d6d63543f28cccc422cb73e8c01))
* **docs:** add SECURITY.md ([#152](https://github.com/Finch-API/finch-api-kotlin/issues/152)) ([4849d7a](https://github.com/Finch-API/finch-api-kotlin/commit/4849d7abf2bb4b2ae8914f5f0092919641fae4af))
* **docs:** document minimum Java version (Java 8) in README ([#178](https://github.com/Finch-API/finch-api-kotlin/issues/178)) ([b512af1](https://github.com/Finch-API/finch-api-kotlin/commit/b512af10a5d7669ae8fb707e6fdae8ef6b0d095e))
* **docs:** fix unused import ([#300](https://github.com/Finch-API/finch-api-kotlin/issues/300)) ([4b4eb41](https://github.com/Finch-API/finch-api-kotlin/commit/4b4eb41d72ade8348ec3def51135f61e63e27ec9))
* **docs:** improve docstrings ([#192](https://github.com/Finch-API/finch-api-kotlin/issues/192)) ([9a930a8](https://github.com/Finch-API/finch-api-kotlin/commit/9a930a87c08f1559474d1d5ecf4dd8ef4d8a5f26))
* **docs:** minor update to formatting of API link in README ([#185](https://github.com/Finch-API/finch-api-kotlin/issues/185)) ([36d3dec](https://github.com/Finch-API/finch-api-kotlin/commit/36d3dec01c3bf63b9c38d219bf36a959357c3302))
* **docs:** reorganize readme ([#373](https://github.com/Finch-API/finch-api-kotlin/issues/373)) ([f888e20](https://github.com/Finch-API/finch-api-kotlin/commit/f888e2091810d2e1f866a5244757f7c18008014d))
* **docs:** update readme ([#298](https://github.com/Finch-API/finch-api-kotlin/issues/298)) ([a41bb91](https://github.com/Finch-API/finch-api-kotlin/commit/a41bb912077b64c423f83372f60766714feeae6e))
* gitignore test server logs ([#173](https://github.com/Finch-API/finch-api-kotlin/issues/173)) ([826252b](https://github.com/Finch-API/finch-api-kotlin/commit/826252b7371f5ffe5e471cdc954e1d5b12920788))
* **interal:** make link to api.md relative ([#84](https://github.com/Finch-API/finch-api-kotlin/issues/84)) ([eb601a8](https://github.com/Finch-API/finch-api-kotlin/commit/eb601a80853bb90dea417a8f2985ef1c17c83ef7))
* **internal:** add and tweak check functions ([#333](https://github.com/Finch-API/finch-api-kotlin/issues/333)) ([b51b4ae](https://github.com/Finch-API/finch-api-kotlin/commit/b51b4aecd6801e9029eb2aaead12ac133bda26a8))
* **internal:** add async service tests ([#385](https://github.com/Finch-API/finch-api-kotlin/issues/385)) ([553a298](https://github.com/Finch-API/finch-api-kotlin/commit/553a298612370db40071c81a2bd2363c672d9468))
* **internal:** add dev scripts ([#162](https://github.com/Finch-API/finch-api-kotlin/issues/162)) ([6361c47](https://github.com/Finch-API/finch-api-kotlin/commit/6361c47e2b87ef1fa41b3d5fe41a1f0fd9b8a415))
* **internal:** add link to openapi spec ([#144](https://github.com/Finch-API/finch-api-kotlin/issues/144)) ([047496f](https://github.com/Finch-API/finch-api-kotlin/commit/047496f4082644a2d230a8288f5dd7057f8dccd7))
* **internal:** add scripts-to-rule-them-all ([#157](https://github.com/Finch-API/finch-api-kotlin/issues/157)) ([9095751](https://github.com/Finch-API/finch-api-kotlin/commit/90957519cde51da274f5f664379afd78f37c6560))
* **internal:** add scripts/mock ([#146](https://github.com/Finch-API/finch-api-kotlin/issues/146)) ([132cab7](https://github.com/Finch-API/finch-api-kotlin/commit/132cab77808a514d54fed35a73790c9a40e892e7))
* **internal:** bump mock server version to ~5.8.0 ([#148](https://github.com/Finch-API/finch-api-kotlin/issues/148)) ([fa382e8](https://github.com/Finch-API/finch-api-kotlin/commit/fa382e877a4dedf6b9d00d1c913d8254e60cec86))
* **internal:** codegen related update ([#187](https://github.com/Finch-API/finch-api-kotlin/issues/187)) ([6a7c1b5](https://github.com/Finch-API/finch-api-kotlin/commit/6a7c1b5674bc6659fd1ea84969b5e1bebc2292ad))
* **internal:** codegen related update ([#218](https://github.com/Finch-API/finch-api-kotlin/issues/218)) ([e01476f](https://github.com/Finch-API/finch-api-kotlin/commit/e01476f58ec74b86e1b4f748de9731770d6b12c9))
* **internal:** codegen related update ([#224](https://github.com/Finch-API/finch-api-kotlin/issues/224)) ([a3f2917](https://github.com/Finch-API/finch-api-kotlin/commit/a3f2917e4913bbe565a6b9e95021cdf80a67dd62))
* **internal:** codegen related update ([#233](https://github.com/Finch-API/finch-api-kotlin/issues/233)) ([ed3418d](https://github.com/Finch-API/finch-api-kotlin/commit/ed3418d77fef4e4a9438257a1ad3c7b2dc1a2cb7))
* **internal:** codegen related update ([#238](https://github.com/Finch-API/finch-api-kotlin/issues/238)) ([37ab674](https://github.com/Finch-API/finch-api-kotlin/commit/37ab674c1d4d22d80b290f4a7101245ce8b1e464))
* **internal:** codegen related update ([#270](https://github.com/Finch-API/finch-api-kotlin/issues/270)) ([8dd08f9](https://github.com/Finch-API/finch-api-kotlin/commit/8dd08f9e251d2ad143ebdc2cbc84aedfed662d24))
* **internal:** codegen related update ([#272](https://github.com/Finch-API/finch-api-kotlin/issues/272)) ([9186b2f](https://github.com/Finch-API/finch-api-kotlin/commit/9186b2f6499090edbe22bf4b4dee2b5bfb1a85e0))
* **internal:** codegen related update ([#279](https://github.com/Finch-API/finch-api-kotlin/issues/279)) ([d3c1d85](https://github.com/Finch-API/finch-api-kotlin/commit/d3c1d850e91bfc6237a47db9a6890eb5d54b2b2e))
* **internal:** codegen related update ([#288](https://github.com/Finch-API/finch-api-kotlin/issues/288)) ([ad6d822](https://github.com/Finch-API/finch-api-kotlin/commit/ad6d822233cd5b39bc3bf0c95328fae5ac31e138))
* **internal:** codegen related update ([#307](https://github.com/Finch-API/finch-api-kotlin/issues/307)) ([52f29c0](https://github.com/Finch-API/finch-api-kotlin/commit/52f29c008493af53c1f5381b2d4e86873e0939e6))
* **internal:** codegen related update ([#308](https://github.com/Finch-API/finch-api-kotlin/issues/308)) ([7dd6993](https://github.com/Finch-API/finch-api-kotlin/commit/7dd6993124af8728f3debe08915a7da407bb360a))
* **internal:** codegen related update ([#321](https://github.com/Finch-API/finch-api-kotlin/issues/321)) ([7aa6d5c](https://github.com/Finch-API/finch-api-kotlin/commit/7aa6d5c833d09ac8870b5a211895a24d2f7867cf))
* **internal:** codegen related update ([#325](https://github.com/Finch-API/finch-api-kotlin/issues/325)) ([1671130](https://github.com/Finch-API/finch-api-kotlin/commit/1671130765f542871215b3b1da7801cb6359d904))
* **internal:** codegen related update ([#336](https://github.com/Finch-API/finch-api-kotlin/issues/336)) ([6c2e9a6](https://github.com/Finch-API/finch-api-kotlin/commit/6c2e9a6fcfcd5434752d7d302a2babd903e7d0f9))
* **internal:** codegen related update ([#354](https://github.com/Finch-API/finch-api-kotlin/issues/354)) ([44b8db6](https://github.com/Finch-API/finch-api-kotlin/commit/44b8db68e8182b91a874a93b06f0f63731ee382e))
* **internal:** codegen related update ([#360](https://github.com/Finch-API/finch-api-kotlin/issues/360)) ([5c484c8](https://github.com/Finch-API/finch-api-kotlin/commit/5c484c870d2fe5b39c8c9f9fa40c0e7e1c48cd50))
* **internal:** codegen related update ([#363](https://github.com/Finch-API/finch-api-kotlin/issues/363)) ([35e130c](https://github.com/Finch-API/finch-api-kotlin/commit/35e130c65f8dcae78c36a9dbda14b5cb60a59def))
* **internal:** codegen related update ([#377](https://github.com/Finch-API/finch-api-kotlin/issues/377)) ([0e33cae](https://github.com/Finch-API/finch-api-kotlin/commit/0e33cae849fe3e6d040f337f76df090da25d52bc))
* **internal:** extract a `checkRequired` function ([#332](https://github.com/Finch-API/finch-api-kotlin/issues/332)) ([6bc8a09](https://github.com/Finch-API/finch-api-kotlin/commit/6bc8a097fb921f612f99c373f90d928d3ab64adb))
* **internal:** fix test ([cf5a3df](https://github.com/Finch-API/finch-api-kotlin/commit/cf5a3dfd0903fd167ed9dc04a7452b439c78a053))
* **internal:** fix up root `build.gradle.kts` formatting ([#326](https://github.com/Finch-API/finch-api-kotlin/issues/326)) ([d0a07a2](https://github.com/Finch-API/finch-api-kotlin/commit/d0a07a222bedd1b6d01d3ab2e3df9cbf89f5e0ba))
* **internal:** formatting ([#132](https://github.com/Finch-API/finch-api-kotlin/issues/132)) ([a1738d5](https://github.com/Finch-API/finch-api-kotlin/commit/a1738d502a6e5b1d4db44443aeaa2b976464c94d))
* **internal:** get rid of configuration cache ([#375](https://github.com/Finch-API/finch-api-kotlin/issues/375)) ([f8fbe13](https://github.com/Finch-API/finch-api-kotlin/commit/f8fbe13b8025fac06a3ea25c2407a7a96f1d98b1))
* **internal:** gradlew v8.7, use gradle task config avoidance APIs ([#136](https://github.com/Finch-API/finch-api-kotlin/issues/136)) ([28999ce](https://github.com/Finch-API/finch-api-kotlin/commit/28999cef464a0411a2679b0200717a2bc967708c))
* **internal:** improve `RetryingHttpClientTest` ([#350](https://github.com/Finch-API/finch-api-kotlin/issues/350)) ([03e0858](https://github.com/Finch-API/finch-api-kotlin/commit/03e0858c9f3b761ffc842ed78b7d4662248136ed))
* **internal:** improve sync service tests ([553a298](https://github.com/Finch-API/finch-api-kotlin/commit/553a298612370db40071c81a2bd2363c672d9468))
* **internal:** make body class constructors private ([f2b29de](https://github.com/Finch-API/finch-api-kotlin/commit/f2b29debc9890afd85598d3525eb4bb638bed7b1))
* **internal:** make body classes for multipart requests ([f2b29de](https://github.com/Finch-API/finch-api-kotlin/commit/f2b29debc9890afd85598d3525eb4bb638bed7b1))
* **internal:** minor formatting/style changes ([c17cde0](https://github.com/Finch-API/finch-api-kotlin/commit/c17cde07a48f647cd75feb6934c3184732eea56f))
* **internal:** minor updates ([#154](https://github.com/Finch-API/finch-api-kotlin/issues/154)) ([0d9bc0d](https://github.com/Finch-API/finch-api-kotlin/commit/0d9bc0df3ed4dd2c1a3b087a3760d27b37bbb31b))
* **internal:** misc formatting changes ([f2b29de](https://github.com/Finch-API/finch-api-kotlin/commit/f2b29debc9890afd85598d3525eb4bb638bed7b1))
* **internal:** optimize build and test perf ([6669dfc](https://github.com/Finch-API/finch-api-kotlin/commit/6669dfcf14a275a3663fe49a8978fc33c641c691))
* **internal:** refactor `ServiceParamsTest` ([#388](https://github.com/Finch-API/finch-api-kotlin/issues/388)) ([02b0fbe](https://github.com/Finch-API/finch-api-kotlin/commit/02b0fbe729679f223ab770765c16d0840118f240))
* **internal:** refactor release environment script ([#85](https://github.com/Finch-API/finch-api-kotlin/issues/85)) ([10f9d12](https://github.com/Finch-API/finch-api-kotlin/commit/10f9d12b4879d4fe95155e85402dcd029f1fcb2b))
* **internal:** remove some unnecessary `constructor` keywords ([904946d](https://github.com/Finch-API/finch-api-kotlin/commit/904946d7204ed7241ef77cacb0e3970a94e87220))
* **internal:** remove unnecessary non-null asserts in tests ([ca386c6](https://github.com/Finch-API/finch-api-kotlin/commit/ca386c68dcd48eeb1f28875242c23601302d3305))
* **internal:** remove unused and expand used wildcard imports ([#292](https://github.com/Finch-API/finch-api-kotlin/issues/292)) ([2c35bc5](https://github.com/Finch-API/finch-api-kotlin/commit/2c35bc58ed926c5518cbd4d8f8ca2ee100cb3091))
* **internal:** remove unused and expand used wildcard imports ([#294](https://github.com/Finch-API/finch-api-kotlin/issues/294)) ([8c80725](https://github.com/Finch-API/finch-api-kotlin/commit/8c807253de23cdc2d29a23b37197c3854caabcb5))
* **internal:** remove unused Gradle imports ([#327](https://github.com/Finch-API/finch-api-kotlin/issues/327)) ([df6fea1](https://github.com/Finch-API/finch-api-kotlin/commit/df6fea19a84e97a7387dc3817e9df576fb7f3254))
* **internal:** remove unused imports ([#287](https://github.com/Finch-API/finch-api-kotlin/issues/287)) ([ec24c01](https://github.com/Finch-API/finch-api-kotlin/commit/ec24c011ae88fce1003823e879f60eb63ba81b77))
* **internal:** remove unused or unnecessary Gradle imports ([#329](https://github.com/Finch-API/finch-api-kotlin/issues/329)) ([5a03e05](https://github.com/Finch-API/finch-api-kotlin/commit/5a03e0558bb12241a18205340eb3b28c1b0b1f5f))
* **internal:** rename internal body classes ([f2b29de](https://github.com/Finch-API/finch-api-kotlin/commit/f2b29debc9890afd85598d3525eb4bb638bed7b1))
* **internal:** rename some tests ([c17cde0](https://github.com/Finch-API/finch-api-kotlin/commit/c17cde07a48f647cd75feb6934c3184732eea56f))
* **internal:** resolve spec formatting issue ([#160](https://github.com/Finch-API/finch-api-kotlin/issues/160)) ([d2c2fde](https://github.com/Finch-API/finch-api-kotlin/commit/d2c2fded7f98e931f3f2cba814d5fbe6b9240f2d))
* **internal:** skip failing tests ([#235](https://github.com/Finch-API/finch-api-kotlin/issues/235)) ([2b0da91](https://github.com/Finch-API/finch-api-kotlin/commit/2b0da9106ba070ca9b90e9524dbaf6c1e6aaaa9a))
* **internal:** support pre-release versioning ([#79](https://github.com/Finch-API/finch-api-kotlin/issues/79)) ([4e47927](https://github.com/Finch-API/finch-api-kotlin/commit/4e4792772a4c6b6385e9946d57c22d92fb5ab728))
* **internal:** swap `checkNotNull` to `checkRequired` ([#338](https://github.com/Finch-API/finch-api-kotlin/issues/338)) ([5549562](https://github.com/Finch-API/finch-api-kotlin/commit/5549562f500ae5b556842e3585d906990ef7b97d))
* **internal:** tweak client options nullability handling ([b51b4ae](https://github.com/Finch-API/finch-api-kotlin/commit/b51b4aecd6801e9029eb2aaead12ac133bda26a8))
* **internal:** update deps ([#95](https://github.com/Finch-API/finch-api-kotlin/issues/95)) ([ac5d280](https://github.com/Finch-API/finch-api-kotlin/commit/ac5d2806ac9e4e4cf7a26a3bdd97352d87a97c1f))
* **internal:** update example values ([#274](https://github.com/Finch-API/finch-api-kotlin/issues/274)) ([3619db4](https://github.com/Finch-API/finch-api-kotlin/commit/3619db4c1a624a0f93708e7592930f40f995e34e))
* **internal:** update formatter ([#368](https://github.com/Finch-API/finch-api-kotlin/issues/368)) ([6669dfc](https://github.com/Finch-API/finch-api-kotlin/commit/6669dfcf14a275a3663fe49a8978fc33c641c691))
* **internal:** update formatting ([939f570](https://github.com/Finch-API/finch-api-kotlin/commit/939f570fe332d7ebb9ccc1d599020f3582a9d63f))
* **internal:** update some formatting in `Values.kt` ([ffd531b](https://github.com/Finch-API/finch-api-kotlin/commit/ffd531b77b4a56c55f5755326cff7a29e5bc968b))
* **internal:** update some gradle formatting ([#331](https://github.com/Finch-API/finch-api-kotlin/issues/331)) ([dcce43c](https://github.com/Finch-API/finch-api-kotlin/commit/dcce43c801861a3d2976e662bf382d94d422bc67))
* **internal:** use `assertNotNull` in tests for type narrowing ([ca386c6](https://github.com/Finch-API/finch-api-kotlin/commit/ca386c68dcd48eeb1f28875242c23601302d3305))
* **internal:** use actions/checkout@v4 for codeflow ([#138](https://github.com/Finch-API/finch-api-kotlin/issues/138)) ([72f0809](https://github.com/Finch-API/finch-api-kotlin/commit/72f0809b2272e83ed1fd507992a8ef7456cd31ee))
* **internal:** use better test example values ([#370](https://github.com/Finch-API/finch-api-kotlin/issues/370)) ([f2b29de](https://github.com/Finch-API/finch-api-kotlin/commit/f2b29debc9890afd85598d3525eb4bb638bed7b1))
* **internal:** version bump ([#252](https://github.com/Finch-API/finch-api-kotlin/issues/252)) ([a2a74f3](https://github.com/Finch-API/finch-api-kotlin/commit/a2a74f3ad9ff797e360d690cc975604e4c74f69d))
* **internal:** version bump ([#268](https://github.com/Finch-API/finch-api-kotlin/issues/268)) ([f138375](https://github.com/Finch-API/finch-api-kotlin/commit/f1383756cd7659eb4cb3d0cf5fc6df92b6cd040c))
* publish to maven central portal ([#275](https://github.com/Finch-API/finch-api-kotlin/issues/275)) ([69737b7](https://github.com/Finch-API/finch-api-kotlin/commit/69737b71e7e84a6fc3291ed4c15cb67b4f290b22))
* rebuild project due to codegen change ([#261](https://github.com/Finch-API/finch-api-kotlin/issues/261)) ([f00547d](https://github.com/Finch-API/finch-api-kotlin/commit/f00547ddd7717e75c846e18762259161b1fa4a92))
* rebuild project due to codegen change ([#264](https://github.com/Finch-API/finch-api-kotlin/issues/264)) ([bfac281](https://github.com/Finch-API/finch-api-kotlin/commit/bfac28167d917c7d543c4823d8d13fe6fcb3706d))
* rebuild project due to codegen change ([#266](https://github.com/Finch-API/finch-api-kotlin/issues/266)) ([4a87e30](https://github.com/Finch-API/finch-api-kotlin/commit/4a87e302a2413e4081cbf6f130fcfeb69f75ef88))
* remove internal-only field ([#109](https://github.com/Finch-API/finch-api-kotlin/issues/109)) ([1d8e47c](https://github.com/Finch-API/finch-api-kotlin/commit/1d8e47cef52fe26c2227963af03a00f5ce967799))
* revert temporary commit ([aaf169d](https://github.com/Finch-API/finch-api-kotlin/commit/aaf169d75db03554d807b5e01804be897ec66e2c))
* simplify examples involving lists ([#334](https://github.com/Finch-API/finch-api-kotlin/issues/334)) ([86445e9](https://github.com/Finch-API/finch-api-kotlin/commit/86445e927bac1edf42f61f078cc4466c0a492430))
* stainless release ([#209](https://github.com/Finch-API/finch-api-kotlin/issues/209)) ([d1cbbec](https://github.com/Finch-API/finch-api-kotlin/commit/d1cbbecb2cfa73f8b65fcc9bfb7977ccd794b6f4))
* sync openapi spec ([#175](https://github.com/Finch-API/finch-api-kotlin/issues/175)) ([0e069d0](https://github.com/Finch-API/finch-api-kotlin/commit/0e069d00eb4253c462b70b380752706255ecfd90))
* temporary commit ([#117](https://github.com/Finch-API/finch-api-kotlin/issues/117)) ([09c5371](https://github.com/Finch-API/finch-api-kotlin/commit/09c53711d2ca4bbb7ea790fb50ad25beb96eb1c8))
* **test:** remove unused imports ([#289](https://github.com/Finch-API/finch-api-kotlin/issues/289)) ([3b506aa](https://github.com/Finch-API/finch-api-kotlin/commit/3b506aae3fd4924502cdb31c5bf6f13c7d63b13f))
* **tests:** example client_id ([#161](https://github.com/Finch-API/finch-api-kotlin/issues/161)) ([dfc0ff1](https://github.com/Finch-API/finch-api-kotlin/commit/dfc0ff19ed8363198bed4be108463dc4512c1f22))
* **tests:** import wiremock.client.WireMock.put ([#128](https://github.com/Finch-API/finch-api-kotlin/issues/128)) ([6bfbd74](https://github.com/Finch-API/finch-api-kotlin/commit/6bfbd74582dcd65818b0bb70d625e1288ed60759))
* **tests:** update client ID example value ([#156](https://github.com/Finch-API/finch-api-kotlin/issues/156)) ([e63017c](https://github.com/Finch-API/finch-api-kotlin/commit/e63017cf1507eb242615acd77754dbc1e55f107a))
* **tests:** update prism version ([#193](https://github.com/Finch-API/finch-api-kotlin/issues/193)) ([73f3e0c](https://github.com/Finch-API/finch-api-kotlin/commit/73f3e0c49a68b79aa5036a6b13661de75285cb61))
* **tests:** update some example values ([#158](https://github.com/Finch-API/finch-api-kotlin/issues/158)) ([66b3e6f](https://github.com/Finch-API/finch-api-kotlin/commit/66b3e6f04d1ef20b975dbfab067add38526a98f6))
* **test:** update some test values ([#366](https://github.com/Finch-API/finch-api-kotlin/issues/366)) ([770a11b](https://github.com/Finch-API/finch-api-kotlin/commit/770a11b9d0c112e2ae3ff883c06b8a1111be29ba))
* **test:** use `JsonValue` instead of `JsonString` ([#290](https://github.com/Finch-API/finch-api-kotlin/issues/290)) ([6ffade2](https://github.com/Finch-API/finch-api-kotlin/commit/6ffade210b111d52147bf5b3dbe66dc6dc6f0ab3))
* update dependency com.diffplug.spotless:spotless-plugin-gradle to v6.25.0 ([#99](https://github.com/Finch-API/finch-api-kotlin/issues/99)) ([58b3578](https://github.com/Finch-API/finch-api-kotlin/commit/58b3578692de6d4187898cbb315d83a041eb8861))
* update dependency com.github.tomakehurst:wiremock-jre8 to v2.35.2 ([#102](https://github.com/Finch-API/finch-api-kotlin/issues/102)) ([1189513](https://github.com/Finch-API/finch-api-kotlin/commit/118951309ba88107a488e3ae1b71afd7db48a319))
* update dependency com.google.guava:guava to v33 ([#100](https://github.com/Finch-API/finch-api-kotlin/issues/100)) ([3b6dac5](https://github.com/Finch-API/finch-api-kotlin/commit/3b6dac5584a10f04937c7a1dd8429430be1db909))
* update dependency com.squareup.okhttp3:okhttp to v4.12.0 ([#98](https://github.com/Finch-API/finch-api-kotlin/issues/98)) ([69d8f4c](https://github.com/Finch-API/finch-api-kotlin/commit/69d8f4c07eb10339d263152488e17fcf482a11d1))
* update dependency org.apache.httpcomponents.client5:httpclient5 to v5.3.1 ([#96](https://github.com/Finch-API/finch-api-kotlin/issues/96)) ([3ab49f8](https://github.com/Finch-API/finch-api-kotlin/commit/3ab49f89260acfc565376e3d1c8d3de1f5b016c8))
* update dependency org.apache.httpcomponents.core5:httpcore5 to v5.2.4 ([#89](https://github.com/Finch-API/finch-api-kotlin/issues/89)) ([4eb123b](https://github.com/Finch-API/finch-api-kotlin/commit/4eb123b6931e4bd5a5e48f9d777c8eb3af44d517))
* update dependency org.assertj:assertj-core to v3.25.3 ([#93](https://github.com/Finch-API/finch-api-kotlin/issues/93)) ([0d28898](https://github.com/Finch-API/finch-api-kotlin/commit/0d2889893579fb1f59c7fd7382528fd2ea156c55))
* update dependency org.assertj:assertj-guava to v3.25.3 ([#94](https://github.com/Finch-API/finch-api-kotlin/issues/94)) ([fa3e2ba](https://github.com/Finch-API/finch-api-kotlin/commit/fa3e2ba0e676b30614f0eae57664fb186ba631e6))
* update dependency org.slf4j:slf4j-simple to v1.7.36 ([#91](https://github.com/Finch-API/finch-api-kotlin/issues/91)) ([cb400d1](https://github.com/Finch-API/finch-api-kotlin/commit/cb400d1f830b9a7abebdbb775d62ebd5d929d295))
* update dependency org.slf4j:slf4j-simple to v2 ([#101](https://github.com/Finch-API/finch-api-kotlin/issues/101)) ([2dc13ce](https://github.com/Finch-API/finch-api-kotlin/commit/2dc13ce680f299899c4fa5cd36e90509f0478ac4))
* update example values in tests and docs ([#284](https://github.com/Finch-API/finch-api-kotlin/issues/284)) ([9d95939](https://github.com/Finch-API/finch-api-kotlin/commit/9d959399b6264fb9b5911b437f58fa666619c071))
* update parameter examples in tests and docs ([#297](https://github.com/Finch-API/finch-api-kotlin/issues/297)) ([79effbf](https://github.com/Finch-API/finch-api-kotlin/commit/79effbfae5f2ec0ad6ea56a852456eed90b7a5f5))
* update reviewers for new teams ([#215](https://github.com/Finch-API/finch-api-kotlin/issues/215)) ([aaf6f3a](https://github.com/Finch-API/finch-api-kotlin/commit/aaf6f3a4fff90fbb472622881455f513c57014eb))
* update some doc strings ([#105](https://github.com/Finch-API/finch-api-kotlin/issues/105)) ([bf9f140](https://github.com/Finch-API/finch-api-kotlin/commit/bf9f140b9278db29f17b310f15d322e5b3b46ad6))


### Documentation

* `async` and `sync` method comments ([#344](https://github.com/Finch-API/finch-api-kotlin/issues/344)) ([588030e](https://github.com/Finch-API/finch-api-kotlin/commit/588030ee0609c97d81ecc61274cf24203be8f22a))
* add client documentation ([#343](https://github.com/Finch-API/finch-api-kotlin/issues/343)) ([f051af9](https://github.com/Finch-API/finch-api-kotlin/commit/f051af9873017a63a273b6e7071c9aad9f3153f2))
* add immutability explanation to readme ([#381](https://github.com/Finch-API/finch-api-kotlin/issues/381)) ([d78ebff](https://github.com/Finch-API/finch-api-kotlin/commit/d78ebffddb54beda54a9ac0ed1a1cd5327bc3407))
* add params class javadocs ([#316](https://github.com/Finch-API/finch-api-kotlin/issues/316)) ([2b4bc9e](https://github.com/Finch-API/finch-api-kotlin/commit/2b4bc9eba8223e510d90029aa9872cb272ea5663))
* add sonatype readme badge ([#335](https://github.com/Finch-API/finch-api-kotlin/issues/335)) ([4f0de20](https://github.com/Finch-API/finch-api-kotlin/commit/4f0de2074f774951c790afdbc0ad54a6aa981a13))
* add source file links to readme ([#382](https://github.com/Finch-API/finch-api-kotlin/issues/382)) ([2f52dbe](https://github.com/Finch-API/finch-api-kotlin/commit/2f52dbe86a32f575fa77689b1080f1aa27cf39dc))
* adjust additional properties example ([#229](https://github.com/Finch-API/finch-api-kotlin/issues/229)) ([832a85c](https://github.com/Finch-API/finch-api-kotlin/commit/832a85c4046b02361d81c213efffedb10c564a5f))
* builder, enum, and union comments ([#346](https://github.com/Finch-API/finch-api-kotlin/issues/346)) ([6df1d4f](https://github.com/Finch-API/finch-api-kotlin/commit/6df1d4fb2d9ba4682daf684431a35409b846164b))
* clarify behavior around employee_size ([#140](https://github.com/Finch-API/finch-api-kotlin/issues/140)) ([ae60d9b](https://github.com/Finch-API/finch-api-kotlin/commit/ae60d9b43d8422d1548b85081b2af6d78db9e60b))
* **examples:** fix example snippets ([783a724](https://github.com/Finch-API/finch-api-kotlin/commit/783a724070fbe37f7a6254d61acb0c8dad8a2de7))
* **examples:** update example values ([#181](https://github.com/Finch-API/finch-api-kotlin/issues/181)) ([05c77a5](https://github.com/Finch-API/finch-api-kotlin/commit/05c77a5c9018018e7af1f46fbd53af519c6c9ec1))
* fix incorrect additional properties info ([#353](https://github.com/Finch-API/finch-api-kotlin/issues/353)) ([56d7193](https://github.com/Finch-API/finch-api-kotlin/commit/56d7193a23d1f246e324c714de90276fc693f903))
* readme parameter tweaks ([553a298](https://github.com/Finch-API/finch-api-kotlin/commit/553a298612370db40071c81a2bd2363c672d9468))
* **readme:** consistent use of sentence case in headings ([#114](https://github.com/Finch-API/finch-api-kotlin/issues/114)) ([58d2785](https://github.com/Finch-API/finch-api-kotlin/commit/58d2785ca8b559e0a6d554a70612d79b3bf1957a))
* update some doc strings ([#107](https://github.com/Finch-API/finch-api-kotlin/issues/107)) ([312cf1d](https://github.com/Finch-API/finch-api-kotlin/commit/312cf1de7fe81dd4374080bd895a22d82fd55a56))


### Styles

* **internal:** explicitly add some method return types ([dcee87c](https://github.com/Finch-API/finch-api-kotlin/commit/dcee87ce9f51d1830cd04c76497dd0219c54c6c3))
* **internal:** make enum value definitions less verbose ([#285](https://github.com/Finch-API/finch-api-kotlin/issues/285)) ([6f0d6b5](https://github.com/Finch-API/finch-api-kotlin/commit/6f0d6b5b03f7b6c57072996210c05b368ed5c0b8))
* **internal:** move enum identity methods to bottom of class ([#286](https://github.com/Finch-API/finch-api-kotlin/issues/286)) ([4707273](https://github.com/Finch-API/finch-api-kotlin/commit/47072735f1a1e7e496914c7146e056043a228ea7))
* **internal:** move headers and query params setters below others ([dcee87c](https://github.com/Finch-API/finch-api-kotlin/commit/dcee87ce9f51d1830cd04c76497dd0219c54c6c3))
* **internal:** simplify existing convenience setters on params ([dcee87c](https://github.com/Finch-API/finch-api-kotlin/commit/dcee87ce9f51d1830cd04c76497dd0219c54c6c3))
* **internal:** sort fields ([#309](https://github.com/Finch-API/finch-api-kotlin/issues/309)) ([c9ee8fd](https://github.com/Finch-API/finch-api-kotlin/commit/c9ee8fdc34b016eaa6bc0a7474ac51fd10103cd1))


### Refactors

* **client:** switch query params objects to use `QueryParams` ([#302](https://github.com/Finch-API/finch-api-kotlin/issues/302)) ([10561ed](https://github.com/Finch-API/finch-api-kotlin/commit/10561eda9b40e1cd5ea789ccf739e9d07b7a4bc8))
* **internal:** extract request preparation logic ([3a1ac70](https://github.com/Finch-API/finch-api-kotlin/commit/3a1ac7011a63a3c18299bfdad97e837dabb5aedc))
* **internal:** use constructor to deserialize json ([#303](https://github.com/Finch-API/finch-api-kotlin/issues/303)) ([b3d70fa](https://github.com/Finch-API/finch-api-kotlin/commit/b3d70fa9dd29c1bad13600904a23894f0594db99))


### Build System

* configure UTF-8 locale in devcontainer ([#133](https://github.com/Finch-API/finch-api-kotlin/issues/133)) ([9c8ea22](https://github.com/Finch-API/finch-api-kotlin/commit/9c8ea225b43680193a2266991b066ac6341becf5))

## 7.1.0 (2025-05-16)

Full Changelog: [v7.0.0...v7.1.0](https://github.com/Finch-API/finch-api-kotlin/compare/v7.0.0...v7.1.0)

### Features

* **api:** api update ([d7970c1](https://github.com/Finch-API/finch-api-kotlin/commit/d7970c1299c60240b1bced8bdca6283c72c7cdff))

## 7.0.0 (2025-05-16)

Full Changelog: [v6.0.0...v7.0.0](https://github.com/Finch-API/finch-api-kotlin/compare/v6.0.0...v7.0.0)

### ⚠ BREAKING CHANGES

* **client:** extract auto pagination to shared classes
* **client:** **Migration:** - If you were referencing the `AutoPager` class on a specific `*Page` or `*PageAsync` type, then you should instead reference the shared `AutoPager` and `AutoPagerAsync` types, under the `core` package
    - If you were referencing `getNextPage` or `getNextPageParams`:
       - Swap to `nextPage()` and `nextPageParams()`
       - Note that these both now return non-nullable types (use `hasNextPage()` before calling these, since they will throw if it's impossible to get another page)

### Features

* **api:** api update ([be19c27](https://github.com/Finch-API/finch-api-kotlin/commit/be19c279be4e6f6e59e0eb79c22bc9b6f84d4dfc))
* **api:** api update ([2c11e32](https://github.com/Finch-API/finch-api-kotlin/commit/2c11e32d1d34dd941ad7891392ee580324de0c97))
* **api:** api update ([3bbbe35](https://github.com/Finch-API/finch-api-kotlin/commit/3bbbe354c2a7463fe37ce45b58e4cc7b2a3157ff))
* **client:** allow providing some params positionally ([c808c38](https://github.com/Finch-API/finch-api-kotlin/commit/c808c38eff78427c590e26c9b162d6e4a0beed8b))
* **client:** extract auto pagination to shared classes ([8c65504](https://github.com/Finch-API/finch-api-kotlin/commit/8c65504aa1255e08bdf00652d5fce34f5b107f25))

## 6.0.0 (2025-05-08)

Full Changelog: [v5.5.0...v6.0.0](https://github.com/Finch-API/finch-api-kotlin/compare/v5.5.0...v6.0.0)

### ⚠ BREAKING CHANGES

* **client:** don't require end-users to specify constants
* **client:** **Migration:** Builder methods that previously accepted a single possible value no longer need to be called.

### Features

* **api:** api update ([631cea1](https://github.com/Finch-API/finch-api-kotlin/commit/631cea180b886016da7ff3e4e77bf9d5c8f25374))
* **api:** api update ([7c4bc22](https://github.com/Finch-API/finch-api-kotlin/commit/7c4bc2200768937218b0867f545ce117535922ea))
* **api:** api update ([8db91ce](https://github.com/Finch-API/finch-api-kotlin/commit/8db91ce17891c5670bd3eb44a8ce406a03b010ec))
* **api:** api update ([459a565](https://github.com/Finch-API/finch-api-kotlin/commit/459a5651c6d243e6e0a89f8af771496d5c58d3c1))
* **api:** api update ([593c8c9](https://github.com/Finch-API/finch-api-kotlin/commit/593c8c9bf158f7c31c77fd4964c5f4f574d3ef47))
* **api:** api update ([3ef0014](https://github.com/Finch-API/finch-api-kotlin/commit/3ef0014ac3d9b75438d97bbaf4a0f725ed009550))
* **api:** api update ([c2f534e](https://github.com/Finch-API/finch-api-kotlin/commit/c2f534e709c893429e0e7ad1e04c0294c4269ee8))
* **api:** api update ([ee72886](https://github.com/Finch-API/finch-api-kotlin/commit/ee728867a41370db0f9b7d2b0cf3682db8f5b2dc))
* **api:** api update ([33a687f](https://github.com/Finch-API/finch-api-kotlin/commit/33a687faa1668dac80b280a98882d210beaa40f0))
* **api:** api update ([c5b9328](https://github.com/Finch-API/finch-api-kotlin/commit/c5b932816333581bbd2eecc0ca0c989f39d40ad1))
* **api:** api update ([2142c9e](https://github.com/Finch-API/finch-api-kotlin/commit/2142c9e8f819dcb639b95727fd6f638e8d17d9f4))
* **api:** api update ([8b23a52](https://github.com/Finch-API/finch-api-kotlin/commit/8b23a527818839e9d008a628fe30e37229dc1e8c))
* **api:** api update ([c11ebd7](https://github.com/Finch-API/finch-api-kotlin/commit/c11ebd76bf8f2d92cc9a7f0407d517019a5be5b8))
* **api:** api update ([ec467ad](https://github.com/Finch-API/finch-api-kotlin/commit/ec467ad5c1f6233f80c7813a7b667724b540fbf6))
* **api:** api update ([a476600](https://github.com/Finch-API/finch-api-kotlin/commit/a47660072bc597aed643213d16e35ac0879b9fe1))
* **api:** api update ([c1ce717](https://github.com/Finch-API/finch-api-kotlin/commit/c1ce71743372630206fa6ebaccdb7818e5451a8b))
* **api:** api update ([21e061a](https://github.com/Finch-API/finch-api-kotlin/commit/21e061a2f0f183908b8fc6e66b072eef24187f12))
* **client:** don't require end-users to specify constants ([4fee798](https://github.com/Finch-API/finch-api-kotlin/commit/4fee798edd120ae2045227bc952ad34fa820967a))


### Chores

* **internal:** remove flaky `-Xbackend-threads=0` option ([02bc21a](https://github.com/Finch-API/finch-api-kotlin/commit/02bc21aa1c692f71827df9c683a9102009180dd3))
* **internal:** update java toolchain ([2482d86](https://github.com/Finch-API/finch-api-kotlin/commit/2482d86a019e0fc2eea17362e6b3803ae5e39058))

## 5.5.0 (2025-04-23)

Full Changelog: [v5.4.0...v5.5.0](https://github.com/Finch-API/finch-api-kotlin/compare/v5.4.0...v5.5.0)

### Features

* **api:** api update ([954cbef](https://github.com/Finch-API/finch-api-kotlin/commit/954cbef48b9aefdad25abea3e7ed227982782dd8))


### Chores

* **ci:** only use depot for staging repos ([0a5095c](https://github.com/Finch-API/finch-api-kotlin/commit/0a5095cc61085a4b71b5ffd5c13dd43ba4d67668))
* **ci:** run on more branches and use depot runners ([4c66fe1](https://github.com/Finch-API/finch-api-kotlin/commit/4c66fe11ebed7cc2e736ede8e2a50bd2bcd3bcbe))
* **internal:** java 17 -&gt; 21 on ci ([5c1afc6](https://github.com/Finch-API/finch-api-kotlin/commit/5c1afc611419410c0880e1020bba1f0cb7285237))

## 5.4.0 (2025-04-22)

Full Changelog: [v5.3.0...v5.4.0](https://github.com/Finch-API/finch-api-kotlin/compare/v5.3.0...v5.4.0)

### Features

* **api:** api update ([e33f7c1](https://github.com/Finch-API/finch-api-kotlin/commit/e33f7c1399bbada24d75faab81ab876d4c5343a8))


### Chores

* **ci:** add timeout thresholds for CI jobs ([b403ee1](https://github.com/Finch-API/finch-api-kotlin/commit/b403ee133d0b9282f012942180fc57c6ee15cd21))

## 5.3.0 (2025-04-18)

Full Changelog: [v5.2.0...v5.3.0](https://github.com/Finch-API/finch-api-kotlin/compare/v5.2.0...v5.3.0)

### Features

* **api:** api update ([925bbef](https://github.com/Finch-API/finch-api-kotlin/commit/925bbef7b02aa1491f2a74cf773272c9ae2a03ad))


### Performance Improvements

* **internal:** improve compilation+test speed ([d02a977](https://github.com/Finch-API/finch-api-kotlin/commit/d02a9774127d594c1298887d5a3a559588772114))


### Documentation

* **client:** update jackson compat error message ([7ed0ef6](https://github.com/Finch-API/finch-api-kotlin/commit/7ed0ef6f37865422c4106ac2522462acca655909))
* explain http client customization ([56d4a3e](https://github.com/Finch-API/finch-api-kotlin/commit/56d4a3e3613e8c7610153df6c17dcc7adf168faa))
* explain jackson compat in readme ([a398943](https://github.com/Finch-API/finch-api-kotlin/commit/a3989439c70f8d2fd9b0b627e11ed77f59403243))
* update documentation links to be more uniform ([362f869](https://github.com/Finch-API/finch-api-kotlin/commit/362f869d455eeebc71b5bf2d772a1a37d1221ce5))

## 5.2.0 (2025-04-12)

Full Changelog: [v5.1.0...v5.2.0](https://github.com/Finch-API/finch-api-kotlin/compare/v5.1.0...v5.2.0)

### Features

* **api:** api update ([7a19c60](https://github.com/Finch-API/finch-api-kotlin/commit/7a19c600b2eedf82e18c0864a9359253ebcf31fa))

## 5.1.0 (2025-04-11)

Full Changelog: [v5.0.0...v5.1.0](https://github.com/Finch-API/finch-api-kotlin/compare/v5.0.0...v5.1.0)

### Features

* **api:** add models for hrs benefits individuals async responses ([62261e3](https://github.com/Finch-API/finch-api-kotlin/commit/62261e3eed2bd62be4e2a8f1acbae57823bb0a4c))
* **api:** api update ([#456](https://github.com/Finch-API/finch-api-kotlin/issues/456)) ([24bb58a](https://github.com/Finch-API/finch-api-kotlin/commit/24bb58a6342773772860245c79b0ede92538e3e9))
* **api:** benefits mutation API endpoints (create benefit, update benefit, enroll individual, unenroll individual) now properly return async response types ([#462](https://github.com/Finch-API/finch-api-kotlin/issues/462)) ([14de68c](https://github.com/Finch-API/finch-api-kotlin/commit/14de68c361024634bc067a416ce07fc74b384e24))
* **client:** make pagination robust to missing data ([5e07a62](https://github.com/Finch-API/finch-api-kotlin/commit/5e07a620efe41e8dfcb7b10926df948e581d6125))
* **client:** support setting base URL via env var ([#458](https://github.com/Finch-API/finch-api-kotlin/issues/458)) ([907b68c](https://github.com/Finch-API/finch-api-kotlin/commit/907b68c23bed48f2077c10777cbc29e817432b53))


### Bug Fixes

* **client:** bump to better jackson version ([#460](https://github.com/Finch-API/finch-api-kotlin/issues/460)) ([aea8670](https://github.com/Finch-API/finch-api-kotlin/commit/aea8670b3fe77609c4a3411480ab602d54d2d088))
* **client:** page compilation error ([903a991](https://github.com/Finch-API/finch-api-kotlin/commit/903a99127dfdabd5204035ee3ae696052f891fd9))


### Chores

* fix typo ([7e47078](https://github.com/Finch-API/finch-api-kotlin/commit/7e4707874de02747737e96d797d9cefc1fb5b89d))
* fix typo ([#463](https://github.com/Finch-API/finch-api-kotlin/issues/463)) ([508f7fe](https://github.com/Finch-API/finch-api-kotlin/commit/508f7feac28525c470a213fb9af77ac8e889242d))
* **internal:** expand CI branch coverage ([#459](https://github.com/Finch-API/finch-api-kotlin/issues/459)) ([262a990](https://github.com/Finch-API/finch-api-kotlin/commit/262a990657fd7207677e4ac75c3b6c05cd4d08d4))
* **internal:** reduce CI branch coverage ([13a3e07](https://github.com/Finch-API/finch-api-kotlin/commit/13a3e07dd84178c965153cf99d689ba9eff305b0))


### Documentation

* add comments for page methods ([5e07a62](https://github.com/Finch-API/finch-api-kotlin/commit/5e07a620efe41e8dfcb7b10926df948e581d6125))


### Refactors

* **client:** deduplicate page response classes ([#461](https://github.com/Finch-API/finch-api-kotlin/issues/461)) ([5e07a62](https://github.com/Finch-API/finch-api-kotlin/commit/5e07a620efe41e8dfcb7b10926df948e581d6125))
* **client:** migrate pages to builder pattern ([#464](https://github.com/Finch-API/finch-api-kotlin/issues/464)) ([401bdcc](https://github.com/Finch-API/finch-api-kotlin/commit/401bdcc65e9a5caf6694e157b250888c0f249a47))

## 5.0.0 (2025-04-08)

Full Changelog: [v4.2.0...v5.0.0](https://github.com/Finch-API/finch-api-kotlin/compare/v4.2.0...v5.0.0)

### ⚠ BREAKING CHANGES

* **client:** refactor exception structure and methods ([#430](https://github.com/Finch-API/finch-api-kotlin/issues/430))
* **client:** refactor multipart formdata impl ([#400](https://github.com/Finch-API/finch-api-kotlin/issues/400))

### Features

* **api:** add new endpoints for pay statement items ([#450](https://github.com/Finch-API/finch-api-kotlin/issues/450)) ([18109bd](https://github.com/Finch-API/finch-api-kotlin/commit/18109bd5ee744769adc48d223347918afd094b4f))
* **api:** api update ([#437](https://github.com/Finch-API/finch-api-kotlin/issues/437)) ([99154d5](https://github.com/Finch-API/finch-api-kotlin/commit/99154d513450d225170362cc6e34b46ad868215f))
* **api:** api update ([#439](https://github.com/Finch-API/finch-api-kotlin/issues/439)) ([7152af1](https://github.com/Finch-API/finch-api-kotlin/commit/7152af1c58e53d26dbf1a93f701dfca4a77e2758))
* **api:** api update ([#441](https://github.com/Finch-API/finch-api-kotlin/issues/441)) ([4058cf3](https://github.com/Finch-API/finch-api-kotlin/commit/4058cf3828b14df64b368921dd618310a50ec225))
* **api:** api update ([#444](https://github.com/Finch-API/finch-api-kotlin/issues/444)) ([7388c11](https://github.com/Finch-API/finch-api-kotlin/commit/7388c11571063d668b4df403e29b2d3827ae6bc4))
* **api:** api update ([#447](https://github.com/Finch-API/finch-api-kotlin/issues/447)) ([5b1c47b](https://github.com/Finch-API/finch-api-kotlin/commit/5b1c47b41ea27930df019b0c04c9cefaefb66cb9))
* **api:** manual updates ([#403](https://github.com/Finch-API/finch-api-kotlin/issues/403)) ([16d8677](https://github.com/Finch-API/finch-api-kotlin/commit/16d86775312af44b4e3f32d984141a06d5b506bd))
* **api:** manual updates ([#451](https://github.com/Finch-API/finch-api-kotlin/issues/451)) ([a586472](https://github.com/Finch-API/finch-api-kotlin/commit/a58647294d2e349144aeed99c49590f6e247e3a2))
* **client:** accept `InputStream` and `Path` for file params ([#405](https://github.com/Finch-API/finch-api-kotlin/issues/405)) ([27de5e1](https://github.com/Finch-API/finch-api-kotlin/commit/27de5e15abfc8a9ed7f4642e6b5bbdd6240c54e2))
* **client:** add enum validation method ([c6ea987](https://github.com/Finch-API/finch-api-kotlin/commit/c6ea987c88a98b8d4cf259fb8643b787ab3bbeba))
* **client:** allow configuring timeouts granularly ([#397](https://github.com/Finch-API/finch-api-kotlin/issues/397)) ([dd98413](https://github.com/Finch-API/finch-api-kotlin/commit/dd9841357f92a8a41601fa346de5f9e025c79fc7))
* **client:** detect binary incompatible jackson versions ([#406](https://github.com/Finch-API/finch-api-kotlin/issues/406)) ([80916e9](https://github.com/Finch-API/finch-api-kotlin/commit/80916e90f29b2cc87f50d4ac1969d035b53c6980))
* **client:** expose request body setter and getter ([#448](https://github.com/Finch-API/finch-api-kotlin/issues/448)) ([cc2ab06](https://github.com/Finch-API/finch-api-kotlin/commit/cc2ab061ce95c367292b87801b939d1b9deff588))
* **client:** make union deserialization more robust ([#445](https://github.com/Finch-API/finch-api-kotlin/issues/445)) ([c6ea987](https://github.com/Finch-API/finch-api-kotlin/commit/c6ea987c88a98b8d4cf259fb8643b787ab3bbeba))
* **client:** support a lower jackson version ([#436](https://github.com/Finch-API/finch-api-kotlin/issues/436)) ([fcb4a7e](https://github.com/Finch-API/finch-api-kotlin/commit/fcb4a7e29e6a7e3de4e10f4a1679c32b31345b9c))
* **client:** support raw response access ([#398](https://github.com/Finch-API/finch-api-kotlin/issues/398)) ([9cca969](https://github.com/Finch-API/finch-api-kotlin/commit/9cca969986582b11a810c356b0f57809928247c2))
* **client:** throw on incompatible jackson version ([fcb4a7e](https://github.com/Finch-API/finch-api-kotlin/commit/fcb4a7e29e6a7e3de4e10f4a1679c32b31345b9c))
* generate and publish docs ([#407](https://github.com/Finch-API/finch-api-kotlin/issues/407)) ([e256f55](https://github.com/Finch-API/finch-api-kotlin/commit/e256f556908531b4102b38e85ddef40753a32bf9))


### Bug Fixes

* **client:** don't call `validate()` during deserialization if we don't have to ([#440](https://github.com/Finch-API/finch-api-kotlin/issues/440)) ([18c1d6d](https://github.com/Finch-API/finch-api-kotlin/commit/18c1d6d46a6cce04ecd220fdb2f37fde083addd5))
* **client:** limit json deserialization coercion ([#442](https://github.com/Finch-API/finch-api-kotlin/issues/442)) ([db26eeb](https://github.com/Finch-API/finch-api-kotlin/commit/db26eeb0666c62e0cb25ac0eb218f8610fb9df8d))
* **client:** map deserialization bug ([a4c911e](https://github.com/Finch-API/finch-api-kotlin/commit/a4c911eb53c95532e77e29e9e9d77d69fbe01180))
* **client:** support kotlin 1.8 runtime ([#427](https://github.com/Finch-API/finch-api-kotlin/issues/427)) ([04f13dc](https://github.com/Finch-API/finch-api-kotlin/commit/04f13dcec720d30c0755e156d2a5933219c56701))
* compilation error ([639fac5](https://github.com/Finch-API/finch-api-kotlin/commit/639fac536177f907f3061e5202bcd9d4d426f8ae))
* pluralize `list` response variables ([#443](https://github.com/Finch-API/finch-api-kotlin/issues/443)) ([f48fb0c](https://github.com/Finch-API/finch-api-kotlin/commit/f48fb0cbe3e8274eebb30fdd9142b9deb8b35322))
* **tests:** fix jackson attributes ([a311953](https://github.com/Finch-API/finch-api-kotlin/commit/a311953b6223b775272fbb4fc3e7846303931fcc))
* **tests:** use async client for async test ([8b0dad1](https://github.com/Finch-API/finch-api-kotlin/commit/8b0dad165462d3cc5e6f386c45ca0c4637bf8c7d))
* unused modifiedParams ([bb5c2d4](https://github.com/Finch-API/finch-api-kotlin/commit/bb5c2d4f791b0247ad54d473bf1ab089b43913fd))


### Performance Improvements

* **client:** cached parsed type in `HttpResponseFor` ([#449](https://github.com/Finch-API/finch-api-kotlin/issues/449)) ([6e18e69](https://github.com/Finch-API/finch-api-kotlin/commit/6e18e698b319feeb92713f9b4603a9ee4805469a))


### Chores

* **client:** refactor exception structure and methods ([#430](https://github.com/Finch-API/finch-api-kotlin/issues/430)) ([eb7edcc](https://github.com/Finch-API/finch-api-kotlin/commit/eb7edcc79064ca532393b9ae4a90d0798813062a))
* **client:** refactor multipart formdata impl ([#400](https://github.com/Finch-API/finch-api-kotlin/issues/400)) ([ad325c9](https://github.com/Finch-API/finch-api-kotlin/commit/ad325c95433c8e10a1879b22ea3e20c3c1e30c71))
* **client:** remove unnecessary json state from some query param classes ([c6ea987](https://github.com/Finch-API/finch-api-kotlin/commit/c6ea987c88a98b8d4cf259fb8643b787ab3bbeba))
* **internal:** add `.kotlin` to `.gitignore` ([#409](https://github.com/Finch-API/finch-api-kotlin/issues/409)) ([bc00379](https://github.com/Finch-API/finch-api-kotlin/commit/bc00379049b13677d643f7ac98b879fd88abd592))
* **internal:** add generated comment ([#421](https://github.com/Finch-API/finch-api-kotlin/issues/421)) ([1050bfe](https://github.com/Finch-API/finch-api-kotlin/commit/1050bfe6c4c6c73350eb24604ce3026441f07846))
* **internal:** add invalid json deserialization tests ([c6ea987](https://github.com/Finch-API/finch-api-kotlin/commit/c6ea987c88a98b8d4cf259fb8643b787ab3bbeba))
* **internal:** add json roundtripping tests ([c6ea987](https://github.com/Finch-API/finch-api-kotlin/commit/c6ea987c88a98b8d4cf259fb8643b787ab3bbeba))
* **internal:** add missing release please block ([#429](https://github.com/Finch-API/finch-api-kotlin/issues/429)) ([ff8c836](https://github.com/Finch-API/finch-api-kotlin/commit/ff8c8365cc17dd74dcd0ba6720179dc9ef659dcf))
* **internal:** add some tests for union classes ([#426](https://github.com/Finch-API/finch-api-kotlin/issues/426)) ([6ed7c3f](https://github.com/Finch-API/finch-api-kotlin/commit/6ed7c3f79de02ff1f16da473f8ac008fa173a0e3))
* **internal:** codegen related update ([df6a44f](https://github.com/Finch-API/finch-api-kotlin/commit/df6a44f8433b212203796c8000663c5e493618f9))
* **internal:** codegen related update ([#413](https://github.com/Finch-API/finch-api-kotlin/issues/413)) ([9a1d608](https://github.com/Finch-API/finch-api-kotlin/commit/9a1d6088c1427197933d2bf4b7c96ad2de9e06ac))
* **internal:** codegen related update ([#414](https://github.com/Finch-API/finch-api-kotlin/issues/414)) ([193f840](https://github.com/Finch-API/finch-api-kotlin/commit/193f8402398cf32ea6fb289375201d054e0b64c1))
* **internal:** codegen related update ([#446](https://github.com/Finch-API/finch-api-kotlin/issues/446)) ([612ff7b](https://github.com/Finch-API/finch-api-kotlin/commit/612ff7b7a47588725d5263c7bff26c5f977b1934))
* **internal:** codegen related update ([#454](https://github.com/Finch-API/finch-api-kotlin/issues/454)) ([8837358](https://github.com/Finch-API/finch-api-kotlin/commit/8837358329abb7d5cdf831af768fb180e1d0b7e0))
* **internal:** delete duplicate tests ([45333d4](https://github.com/Finch-API/finch-api-kotlin/commit/45333d43f575b991aa96c00030acb07050f060e7))
* **internal:** delete unused methods and annotations ([#438](https://github.com/Finch-API/finch-api-kotlin/issues/438)) ([a4c911e](https://github.com/Finch-API/finch-api-kotlin/commit/a4c911eb53c95532e77e29e9e9d77d69fbe01180))
* **internal:** generate more tests ([fdfdaef](https://github.com/Finch-API/finch-api-kotlin/commit/fdfdaef3f4a632cc877d098f1e3bdc0f2438bca0))
* **internal:** make multipart assertions more robust ([c231421](https://github.com/Finch-API/finch-api-kotlin/commit/c23142182506f3170ae93bbdaff5b76d59324d46))
* **internal:** make test classes internal ([#420](https://github.com/Finch-API/finch-api-kotlin/issues/420)) ([669c377](https://github.com/Finch-API/finch-api-kotlin/commit/669c37744f08cc62cecb7fedc6c68617e6c3348a))
* **internal:** reenable warnings as errors ([#410](https://github.com/Finch-API/finch-api-kotlin/issues/410)) ([b358cc6](https://github.com/Finch-API/finch-api-kotlin/commit/b358cc65daa1670b4d2df4e10c0e453eadf37ede))
* **internal:** refactor `ErrorHandlingTest` ([#396](https://github.com/Finch-API/finch-api-kotlin/issues/396)) ([dbd1c39](https://github.com/Finch-API/finch-api-kotlin/commit/dbd1c3972eb1c9ade4ab210bedef7b6cfeefb883))
* **internal:** refactor enum query param serialization ([#428](https://github.com/Finch-API/finch-api-kotlin/issues/428)) ([a624b4c](https://github.com/Finch-API/finch-api-kotlin/commit/a624b4c1dd1a31d4e1e1be181f5cc0f1488c9d77))
* **internal:** refactor query param serialization impl and tests ([#423](https://github.com/Finch-API/finch-api-kotlin/issues/423)) ([7af80e8](https://github.com/Finch-API/finch-api-kotlin/commit/7af80e87f9d4e1dfec4c6e8bb6585903256b3a3e))
* **internal:** refactor some test assertions ([45333d4](https://github.com/Finch-API/finch-api-kotlin/commit/45333d43f575b991aa96c00030acb07050f060e7))
* **internal:** reformat some tests ([#425](https://github.com/Finch-API/finch-api-kotlin/issues/425)) ([fdfdaef](https://github.com/Finch-API/finch-api-kotlin/commit/fdfdaef3f4a632cc877d098f1e3bdc0f2438bca0))
* **internal:** remove unnecessary `assertNotNull` calls ([c231421](https://github.com/Finch-API/finch-api-kotlin/commit/c23142182506f3170ae93bbdaff5b76d59324d46))
* **internal:** remove unnecessary import ([#433](https://github.com/Finch-API/finch-api-kotlin/issues/433)) ([939c3f0](https://github.com/Finch-API/finch-api-kotlin/commit/939c3f0377eb5cf1c8db2a1373f79bda96277953))
* **internal:** rename `getPathParam` ([#424](https://github.com/Finch-API/finch-api-kotlin/issues/424)) ([45333d4](https://github.com/Finch-API/finch-api-kotlin/commit/45333d43f575b991aa96c00030acb07050f060e7))
* **internal:** reorder some params methodsc ([45333d4](https://github.com/Finch-API/finch-api-kotlin/commit/45333d43f575b991aa96c00030acb07050f060e7))
* **tests:** improve enum examples ([#455](https://github.com/Finch-API/finch-api-kotlin/issues/455)) ([1d739be](https://github.com/Finch-API/finch-api-kotlin/commit/1d739be9cc76b6b162a46538084f7c71f44e89b2))


### Documentation

* add `build` method comments ([#422](https://github.com/Finch-API/finch-api-kotlin/issues/422)) ([b5e44c1](https://github.com/Finch-API/finch-api-kotlin/commit/b5e44c1fb6f77195ea259c1f56ea2d28222209e3))
* add comments to `JsonField` classes ([#452](https://github.com/Finch-API/finch-api-kotlin/issues/452)) ([e1b86ee](https://github.com/Finch-API/finch-api-kotlin/commit/e1b86ee903e38bb24607bbba8876039af7cdc148))
* add raw response readme documentation ([#401](https://github.com/Finch-API/finch-api-kotlin/issues/401)) ([392a4f5](https://github.com/Finch-API/finch-api-kotlin/commit/392a4f5295ba9054e13cfcf3c40982ff9b818390))
* deduplicate and refine comments ([#419](https://github.com/Finch-API/finch-api-kotlin/issues/419)) ([323ca8a](https://github.com/Finch-API/finch-api-kotlin/commit/323ca8a79de71d9d1c10028fe2ad7c1fae714304))
* document `JsonValue` construction in readme ([#412](https://github.com/Finch-API/finch-api-kotlin/issues/412)) ([c4242ea](https://github.com/Finch-API/finch-api-kotlin/commit/c4242eafba90e50a40183ccd6c8a2307e1a0e011))
* document how to forcibly omit required field ([d5806a9](https://github.com/Finch-API/finch-api-kotlin/commit/d5806a99518c0cd5322d36b71a795eb30db0193d))
* minor readme tweak ([#435](https://github.com/Finch-API/finch-api-kotlin/issues/435)) ([06e8f5d](https://github.com/Finch-API/finch-api-kotlin/commit/06e8f5d7e2f76aa18cbd8fa434bc23100ba439f0))
* note required fields in `builder` javadoc ([#402](https://github.com/Finch-API/finch-api-kotlin/issues/402)) ([efe6e4a](https://github.com/Finch-API/finch-api-kotlin/commit/efe6e4a95f97c04becba285bcef4d0501ed691d6))
* refine comments on multipart params ([#432](https://github.com/Finch-API/finch-api-kotlin/issues/432)) ([c231421](https://github.com/Finch-API/finch-api-kotlin/commit/c23142182506f3170ae93bbdaff5b76d59324d46))
* revise readme docs about nested params ([#411](https://github.com/Finch-API/finch-api-kotlin/issues/411)) ([f3cd477](https://github.com/Finch-API/finch-api-kotlin/commit/f3cd477d98000d1ece5a1d87d7482b95fb488809))
* swap examples used in readme ([#453](https://github.com/Finch-API/finch-api-kotlin/issues/453)) ([d5806a9](https://github.com/Finch-API/finch-api-kotlin/commit/d5806a99518c0cd5322d36b71a795eb30db0193d))
* update readme exception docs ([#434](https://github.com/Finch-API/finch-api-kotlin/issues/434)) ([10e359d](https://github.com/Finch-API/finch-api-kotlin/commit/10e359d984ae1393fc085df20328551bf76992f4))
* update URLs from stainlessapi.com to stainless.com ([#394](https://github.com/Finch-API/finch-api-kotlin/issues/394)) ([f05fed1](https://github.com/Finch-API/finch-api-kotlin/commit/f05fed18f4dd3ffdfb2fb7b48f7726eef4213fe3))

## 4.2.0 (2025-02-27)

Full Changelog: [v4.1.0...v4.2.0](https://github.com/Finch-API/finch-api-kotlin/compare/v4.1.0...v4.2.0)

### Features

* **api:** api update ([#391](https://github.com/Finch-API/finch-api-kotlin/issues/391)) ([e5d8883](https://github.com/Finch-API/finch-api-kotlin/commit/e5d8883f562f58072bd816ab5926104a21d7fd8e))


### Chores

* **client:** use deep identity methods for primitive array types ([#386](https://github.com/Finch-API/finch-api-kotlin/issues/386)) ([02aea8c](https://github.com/Finch-API/finch-api-kotlin/commit/02aea8c8b8ee6b95817715236dde0dc5e36f1deb))
* **internal:** refactor `ServiceParamsTest` ([#388](https://github.com/Finch-API/finch-api-kotlin/issues/388)) ([983dad9](https://github.com/Finch-API/finch-api-kotlin/commit/983dad92af13921946256a52a6072dbe878392e9))

## 4.1.0 (2025-02-26)

Full Changelog: [v4.0.2...v4.1.0](https://github.com/Finch-API/finch-api-kotlin/compare/v4.0.2...v4.1.0)

### Features

* **api:** api update ([#383](https://github.com/Finch-API/finch-api-kotlin/issues/383)) ([1979ad1](https://github.com/Finch-API/finch-api-kotlin/commit/1979ad1f022c2671e5e0c14691db3ffc17b4709c))
* **client:** allow omitting params object when none required ([#384](https://github.com/Finch-API/finch-api-kotlin/issues/384)) ([0a9823d](https://github.com/Finch-API/finch-api-kotlin/commit/0a9823d8a374ec4e6b8fa2379239eb0c247327db))
* **client:** support `JsonField#asX()` for known values ([#372](https://github.com/Finch-API/finch-api-kotlin/issues/372)) ([52e9af1](https://github.com/Finch-API/finch-api-kotlin/commit/52e9af1bacdc2103de7fdef552409076c8f63747))
* **client:** update enum `asX` methods ([#371](https://github.com/Finch-API/finch-api-kotlin/issues/371)) ([43cce41](https://github.com/Finch-API/finch-api-kotlin/commit/43cce415d8da2dc25cd2218e482cba55e8f5c5dc))


### Bug Fixes

* **client:** mark some request bodies as optional ([#380](https://github.com/Finch-API/finch-api-kotlin/issues/380)) ([1e07ee4](https://github.com/Finch-API/finch-api-kotlin/commit/1e07ee49679232c6500846af3c5a9b0bd2d5c424))


### Chores

* **ci:** update gradle actions to v4 ([#376](https://github.com/Finch-API/finch-api-kotlin/issues/376)) ([f46e8d4](https://github.com/Finch-API/finch-api-kotlin/commit/f46e8d49b64a2614ed20b120fbf52956e5895fa2))
* **client:** remove checked exception related code ([#378](https://github.com/Finch-API/finch-api-kotlin/issues/378)) ([e9bb534](https://github.com/Finch-API/finch-api-kotlin/commit/e9bb53429ee802fe09791ef9a27ab2355873c117))
* **docs:** add faq to readme ([#379](https://github.com/Finch-API/finch-api-kotlin/issues/379)) ([8c10cff](https://github.com/Finch-API/finch-api-kotlin/commit/8c10cff3275a3010ff075b62e599bdab81461734))
* **docs:** reorganize readme ([#373](https://github.com/Finch-API/finch-api-kotlin/issues/373)) ([565415d](https://github.com/Finch-API/finch-api-kotlin/commit/565415d9847a1ff51fc3c5e31097c8415c429ecb))
* **internal:** add async service tests ([#385](https://github.com/Finch-API/finch-api-kotlin/issues/385)) ([bac77be](https://github.com/Finch-API/finch-api-kotlin/commit/bac77befec34928d0e4418ca61d0878115ce8725))
* **internal:** codegen related update ([#377](https://github.com/Finch-API/finch-api-kotlin/issues/377)) ([d3f1571](https://github.com/Finch-API/finch-api-kotlin/commit/d3f15719a368a25650b90ad5ae3c7cb2db316830))
* **internal:** get rid of configuration cache ([#375](https://github.com/Finch-API/finch-api-kotlin/issues/375)) ([92be5c4](https://github.com/Finch-API/finch-api-kotlin/commit/92be5c42ffffb6a4f685bded5ed31428a7432c6c))
* **internal:** improve sync service tests ([bac77be](https://github.com/Finch-API/finch-api-kotlin/commit/bac77befec34928d0e4418ca61d0878115ce8725))
* **internal:** make body class constructors private ([be1aa10](https://github.com/Finch-API/finch-api-kotlin/commit/be1aa10cf4cff6b4421f68b90bcedc70fbb124a2))
* **internal:** make body classes for multipart requests ([be1aa10](https://github.com/Finch-API/finch-api-kotlin/commit/be1aa10cf4cff6b4421f68b90bcedc70fbb124a2))
* **internal:** misc formatting changes ([be1aa10](https://github.com/Finch-API/finch-api-kotlin/commit/be1aa10cf4cff6b4421f68b90bcedc70fbb124a2))
* **internal:** optimize build and test perf ([5edf995](https://github.com/Finch-API/finch-api-kotlin/commit/5edf995e861371bfb817cb0ba475e07cd7279a16))
* **internal:** remove unnecessary non-null asserts in tests ([1e07ee4](https://github.com/Finch-API/finch-api-kotlin/commit/1e07ee49679232c6500846af3c5a9b0bd2d5c424))
* **internal:** rename internal body classes ([be1aa10](https://github.com/Finch-API/finch-api-kotlin/commit/be1aa10cf4cff6b4421f68b90bcedc70fbb124a2))
* **internal:** update formatter ([#368](https://github.com/Finch-API/finch-api-kotlin/issues/368)) ([5edf995](https://github.com/Finch-API/finch-api-kotlin/commit/5edf995e861371bfb817cb0ba475e07cd7279a16))
* **internal:** update formatting ([94e49ed](https://github.com/Finch-API/finch-api-kotlin/commit/94e49ed464836e89c8ec0be968d844543d0f19bd))
* **internal:** update some formatting in `Values.kt` ([52e9af1](https://github.com/Finch-API/finch-api-kotlin/commit/52e9af1bacdc2103de7fdef552409076c8f63747))
* **internal:** use `assertNotNull` in tests for type narrowing ([1e07ee4](https://github.com/Finch-API/finch-api-kotlin/commit/1e07ee49679232c6500846af3c5a9b0bd2d5c424))
* **internal:** use better test example values ([#370](https://github.com/Finch-API/finch-api-kotlin/issues/370)) ([be1aa10](https://github.com/Finch-API/finch-api-kotlin/commit/be1aa10cf4cff6b4421f68b90bcedc70fbb124a2))
* **test:** update some test values ([#366](https://github.com/Finch-API/finch-api-kotlin/issues/366)) ([bb7a194](https://github.com/Finch-API/finch-api-kotlin/commit/bb7a194175ef1a149df8b070233cbe51010e2a06))


### Documentation

* add immutability explanation to readme ([#381](https://github.com/Finch-API/finch-api-kotlin/issues/381)) ([3f492ff](https://github.com/Finch-API/finch-api-kotlin/commit/3f492ff9467a40e9cc668f4dea7de7ed58f51b53))
* add source file links to readme ([#382](https://github.com/Finch-API/finch-api-kotlin/issues/382)) ([0bec292](https://github.com/Finch-API/finch-api-kotlin/commit/0bec29282bf18b38be8f470295be10c2d62de5d3))
* readme parameter tweaks ([bac77be](https://github.com/Finch-API/finch-api-kotlin/commit/bac77befec34928d0e4418ca61d0878115ce8725))

## 4.0.2 (2025-02-12)

Full Changelog: [v4.0.1...v4.0.2](https://github.com/Finch-API/finch-api-kotlin/compare/v4.0.1...v4.0.2)

### Chores

* **internal:** codegen related update ([#363](https://github.com/Finch-API/finch-api-kotlin/issues/363)) ([c2e67e5](https://github.com/Finch-API/finch-api-kotlin/commit/c2e67e5f85a991a00b1c0a6df058dd3f832a11a7))

## 4.0.1 (2025-02-11)

Full Changelog: [v4.0.0...v4.0.1](https://github.com/Finch-API/finch-api-kotlin/compare/v4.0.0...v4.0.1)

### Chores

* **internal:** codegen related update ([#360](https://github.com/Finch-API/finch-api-kotlin/issues/360)) ([aa5775f](https://github.com/Finch-API/finch-api-kotlin/commit/aa5775f65fbe18341be4c8e47b0b875cf1250390))

## 4.0.0 (2025-02-05)

Full Changelog: [v3.3.0...v4.0.0](https://github.com/Finch-API/finch-api-kotlin/compare/v3.3.0...v4.0.0)

### ⚠ BREAKING CHANGES

* **client:** better union variant method and variable names ([#339](https://github.com/Finch-API/finch-api-kotlin/issues/339))

### Features

* **api:** api update ([#347](https://github.com/Finch-API/finch-api-kotlin/issues/347)) ([04d6a87](https://github.com/Finch-API/finch-api-kotlin/commit/04d6a873898c3d98514831634922f914d652ce7e))
* **api:** api update ([#355](https://github.com/Finch-API/finch-api-kotlin/issues/355)) ([9a726a4](https://github.com/Finch-API/finch-api-kotlin/commit/9a726a4e1c6ad6a4ea9777307e8caeb68d80113b))
* **api:** api update ([#356](https://github.com/Finch-API/finch-api-kotlin/issues/356)) ([7092a04](https://github.com/Finch-API/finch-api-kotlin/commit/7092a042cd80e9d90d1283408151341b8ba820fd))
* **client:** add `_queryParams` and `_headers` methods ([#348](https://github.com/Finch-API/finch-api-kotlin/issues/348)) ([04aaaa9](https://github.com/Finch-API/finch-api-kotlin/commit/04aaaa9523019e0fca68488b8952e0a37256bd1a))
* **client:** add `close` method ([#341](https://github.com/Finch-API/finch-api-kotlin/issues/341)) ([825e883](https://github.com/Finch-API/finch-api-kotlin/commit/825e883b3c61e26bc8ada110e3c85a5ad40141f6))
* **client:** better union variant method and variable names ([#339](https://github.com/Finch-API/finch-api-kotlin/issues/339)) ([e81ed75](https://github.com/Finch-API/finch-api-kotlin/commit/e81ed7546f0c0dd961c30dcb11195e88bdf6ba73))
* **client:** send client-side timeout headers ([#357](https://github.com/Finch-API/finch-api-kotlin/issues/357)) ([a6c35fb](https://github.com/Finch-API/finch-api-kotlin/commit/a6c35fb2649642eca7e1665298a8376331620626))


### Bug Fixes

* **api:** add missing `@MustBeClosed` annotations ([#358](https://github.com/Finch-API/finch-api-kotlin/issues/358)) ([3508adc](https://github.com/Finch-API/finch-api-kotlin/commit/3508adc927bfb80ee0416f82d04e51cab7a2b121))
* **api:** switch `CompletableFuture&lt;Void&gt;` to `CompletableFuture<Void?>` ([3508adc](https://github.com/Finch-API/finch-api-kotlin/commit/3508adc927bfb80ee0416f82d04e51cab7a2b121))
* **client:** add missing validation calls on response ([3508adc](https://github.com/Finch-API/finch-api-kotlin/commit/3508adc927bfb80ee0416f82d04e51cab7a2b121))
* **client:** always provide a body for `PATCH` methods ([3508adc](https://github.com/Finch-API/finch-api-kotlin/commit/3508adc927bfb80ee0416f82d04e51cab7a2b121))
* **client:** compiler errors ([#351](https://github.com/Finch-API/finch-api-kotlin/issues/351)) ([315a715](https://github.com/Finch-API/finch-api-kotlin/commit/315a715ceadea7880693bfadfdeafbc608899dbe))
* **client:** don't leak responses when retrying ([#352](https://github.com/Finch-API/finch-api-kotlin/issues/352)) ([b1c1eed](https://github.com/Finch-API/finch-api-kotlin/commit/b1c1eed8f35b4693e0bac5bccc59cfe0577e5efd))
* **client:** make some classes and constructors non-public ([#345](https://github.com/Finch-API/finch-api-kotlin/issues/345)) ([9f577fb](https://github.com/Finch-API/finch-api-kotlin/commit/9f577fb6ad6bb0b3f642dcb448e763e42ba7e17e))


### Chores

* add max retries to test ([#340](https://github.com/Finch-API/finch-api-kotlin/issues/340)) ([8a156a6](https://github.com/Finch-API/finch-api-kotlin/commit/8a156a671b87f3944e2bf3566412ebeec2f34498))
* **internal:** add and tweak check functions ([#333](https://github.com/Finch-API/finch-api-kotlin/issues/333)) ([a1f86a6](https://github.com/Finch-API/finch-api-kotlin/commit/a1f86a64cd9c5f4d576b5d941aad1620279191ca))
* **internal:** codegen related update ([#336](https://github.com/Finch-API/finch-api-kotlin/issues/336)) ([c5c9430](https://github.com/Finch-API/finch-api-kotlin/commit/c5c94303029e3a626bd835f1b62ef90948f0d4d7))
* **internal:** codegen related update ([#354](https://github.com/Finch-API/finch-api-kotlin/issues/354)) ([f29354f](https://github.com/Finch-API/finch-api-kotlin/commit/f29354fa8762b1b449fbfd77c5d13e4ecd7fb73a))
* **internal:** extract a `checkRequired` function ([#332](https://github.com/Finch-API/finch-api-kotlin/issues/332)) ([5935caa](https://github.com/Finch-API/finch-api-kotlin/commit/5935caa32c706c02239eaa12b7bd9e83a68c756c))
* **internal:** improve `RetryingHttpClientTest` ([#350](https://github.com/Finch-API/finch-api-kotlin/issues/350)) ([788ef10](https://github.com/Finch-API/finch-api-kotlin/commit/788ef10a6337cc0d0b9f86e84491b70509dcc1d0))
* **internal:** minor formatting/style changes ([3508adc](https://github.com/Finch-API/finch-api-kotlin/commit/3508adc927bfb80ee0416f82d04e51cab7a2b121))
* **internal:** remove some unnecessary `constructor` keywords ([9f577fb](https://github.com/Finch-API/finch-api-kotlin/commit/9f577fb6ad6bb0b3f642dcb448e763e42ba7e17e))
* **internal:** remove unused or unnecessary Gradle imports ([#329](https://github.com/Finch-API/finch-api-kotlin/issues/329)) ([185e8d4](https://github.com/Finch-API/finch-api-kotlin/commit/185e8d4692279092dbb7081690554471b1555f59))
* **internal:** rename some tests ([3508adc](https://github.com/Finch-API/finch-api-kotlin/commit/3508adc927bfb80ee0416f82d04e51cab7a2b121))
* **internal:** swap `checkNotNull` to `checkRequired` ([#338](https://github.com/Finch-API/finch-api-kotlin/issues/338)) ([b59e3d9](https://github.com/Finch-API/finch-api-kotlin/commit/b59e3d96bb509a58c5b18200fb272de4bef7e5ea))
* **internal:** tweak client options nullability handling ([a1f86a6](https://github.com/Finch-API/finch-api-kotlin/commit/a1f86a64cd9c5f4d576b5d941aad1620279191ca))
* **internal:** update some gradle formatting ([#331](https://github.com/Finch-API/finch-api-kotlin/issues/331)) ([2c357e4](https://github.com/Finch-API/finch-api-kotlin/commit/2c357e4fda18da5c41ca1aa8f98f39e2093d3376))
* simplify examples involving lists ([#334](https://github.com/Finch-API/finch-api-kotlin/issues/334)) ([05e5597](https://github.com/Finch-API/finch-api-kotlin/commit/05e559763038207867fbfba43e57f161ec90a7a6))


### Documentation

* `async` and `sync` method comments ([#344](https://github.com/Finch-API/finch-api-kotlin/issues/344)) ([dc20094](https://github.com/Finch-API/finch-api-kotlin/commit/dc2009480a1124f7bb48d2faf2fa654d8350c22c))
* add client documentation ([#343](https://github.com/Finch-API/finch-api-kotlin/issues/343)) ([ffc8d25](https://github.com/Finch-API/finch-api-kotlin/commit/ffc8d2578ba298837768183f96d15da1cefb0f1c))
* add sonatype readme badge ([#335](https://github.com/Finch-API/finch-api-kotlin/issues/335)) ([6806444](https://github.com/Finch-API/finch-api-kotlin/commit/680644410925b203ecc49c51c2020ff545cc4ba8))
* builder, enum, and union comments ([#346](https://github.com/Finch-API/finch-api-kotlin/issues/346)) ([c60ef22](https://github.com/Finch-API/finch-api-kotlin/commit/c60ef22ba308cace6e5c5251b1a4d51b23175536))
* fix incorrect additional properties info ([#353](https://github.com/Finch-API/finch-api-kotlin/issues/353)) ([14f8de0](https://github.com/Finch-API/finch-api-kotlin/commit/14f8de0b993ae413a95f492a2638a8142287f2e4))


### Refactors

* **internal:** extract request preparation logic ([04aaaa9](https://github.com/Finch-API/finch-api-kotlin/commit/04aaaa9523019e0fca68488b8952e0a37256bd1a))

## 3.3.0 (2025-01-13)

Full Changelog: [v3.2.0...v3.3.0](https://github.com/Finch-API/finch-api-kotlin/compare/v3.2.0...v3.3.0)

### Features

* **api:** api update ([#323](https://github.com/Finch-API/finch-api-kotlin/issues/323)) ([14fdd9c](https://github.com/Finch-API/finch-api-kotlin/commit/14fdd9cfec5a7ad293686c89d1166ff5bbf2c9d5))


### Chores

* **internal:** codegen related update ([#325](https://github.com/Finch-API/finch-api-kotlin/issues/325)) ([4a3a195](https://github.com/Finch-API/finch-api-kotlin/commit/4a3a19537b032085b9550cbe74b2778785672156))
* **internal:** fix up root `build.gradle.kts` formatting ([#326](https://github.com/Finch-API/finch-api-kotlin/issues/326)) ([628ef46](https://github.com/Finch-API/finch-api-kotlin/commit/628ef46495035b04c0fa2ece6170744d26e5657b))
* **internal:** remove unused Gradle imports ([#327](https://github.com/Finch-API/finch-api-kotlin/issues/327)) ([0a1b324](https://github.com/Finch-API/finch-api-kotlin/commit/0a1b32437ea63f88b301ea8c2be39c48c18a8cc5))

## 3.2.0 (2025-01-08)

Full Changelog: [v3.1.1...v3.2.0](https://github.com/Finch-API/finch-api-kotlin/compare/v3.1.1...v3.2.0)

### Features

* **client:** add various convenience setters to models ([#319](https://github.com/Finch-API/finch-api-kotlin/issues/319)) ([8d2ac5a](https://github.com/Finch-API/finch-api-kotlin/commit/8d2ac5aea6d94e90b63088b11fc22296681fe44e))
* **client:** allow setting arbitrary JSON for top-level body params ([8d2ac5a](https://github.com/Finch-API/finch-api-kotlin/commit/8d2ac5aea6d94e90b63088b11fc22296681fe44e))
* **client:** expose getters for `JsonField` of body params ([8d2ac5a](https://github.com/Finch-API/finch-api-kotlin/commit/8d2ac5aea6d94e90b63088b11fc22296681fe44e))


### Bug Fixes

* **client:** consistently throw on omitting required fields ([8d2ac5a](https://github.com/Finch-API/finch-api-kotlin/commit/8d2ac5aea6d94e90b63088b11fc22296681fe44e))
* **client:** convert `JsonField` containing list type to mutable in builder ([8d2ac5a](https://github.com/Finch-API/finch-api-kotlin/commit/8d2ac5aea6d94e90b63088b11fc22296681fe44e))


### Chores

* **internal:** codegen related update ([#321](https://github.com/Finch-API/finch-api-kotlin/issues/321)) ([a0433d7](https://github.com/Finch-API/finch-api-kotlin/commit/a0433d72596b91f1cc48159d15b13fd1a2ff3a1b))


### Styles

* **internal:** explicitly add some method return types ([8d2ac5a](https://github.com/Finch-API/finch-api-kotlin/commit/8d2ac5aea6d94e90b63088b11fc22296681fe44e))
* **internal:** move headers and query params setters below others ([8d2ac5a](https://github.com/Finch-API/finch-api-kotlin/commit/8d2ac5aea6d94e90b63088b11fc22296681fe44e))
* **internal:** simplify existing convenience setters on params ([8d2ac5a](https://github.com/Finch-API/finch-api-kotlin/commit/8d2ac5aea6d94e90b63088b11fc22296681fe44e))

## 3.1.1 (2025-01-07)

Full Changelog: [v3.1.0...v3.1.1](https://github.com/Finch-API/finch-api-kotlin/compare/v3.1.0...v3.1.1)

### Documentation

* add params class javadocs ([#316](https://github.com/Finch-API/finch-api-kotlin/issues/316)) ([2c5e284](https://github.com/Finch-API/finch-api-kotlin/commit/2c5e2847fcf6a4ca14c2544485cc237d57e54ba8))

## 3.1.0 (2025-01-07)

Full Changelog: [v3.0.0...v3.1.0](https://github.com/Finch-API/finch-api-kotlin/compare/v3.0.0...v3.1.0)

### Features

* **api:** manual updates ([#312](https://github.com/Finch-API/finch-api-kotlin/issues/312)) ([04943b0](https://github.com/Finch-API/finch-api-kotlin/commit/04943b03cdd586318e784e3e5f22a23f33247acf))

## 3.0.0 (2025-01-06)

Full Changelog: [v2.0.0...v3.0.0](https://github.com/Finch-API/finch-api-kotlin/compare/v2.0.0...v3.0.0)

### ⚠ BREAKING CHANGES

* **client:** switch query params objects to use `QueryParams` ([#302](https://github.com/Finch-API/finch-api-kotlin/issues/302))

### Bug Fixes

* **client:** allow passing null for nullable fields where missing ([#310](https://github.com/Finch-API/finch-api-kotlin/issues/310)) ([91b2080](https://github.com/Finch-API/finch-api-kotlin/commit/91b2080787df3b1a8878aca3109880d39bba8a2b))


### Chores

* **docs:** fix unused import ([#300](https://github.com/Finch-API/finch-api-kotlin/issues/300)) ([3f95d20](https://github.com/Finch-API/finch-api-kotlin/commit/3f95d201ed7277a510fb0c0e38d20069ddf9103b))
* **internal:** codegen related update ([#307](https://github.com/Finch-API/finch-api-kotlin/issues/307)) ([2eab057](https://github.com/Finch-API/finch-api-kotlin/commit/2eab057b855037bceeead1eeefee250654462084))
* **internal:** codegen related update ([#308](https://github.com/Finch-API/finch-api-kotlin/issues/308)) ([b09374c](https://github.com/Finch-API/finch-api-kotlin/commit/b09374c46221ab6cfb331416bc7b07ef760ad424))


### Styles

* **internal:** sort fields ([#309](https://github.com/Finch-API/finch-api-kotlin/issues/309)) ([e3069bf](https://github.com/Finch-API/finch-api-kotlin/commit/e3069bf0cde899197a8367497c9a0a09384478e2))


### Refactors

* **client:** switch query params objects to use `QueryParams` ([#302](https://github.com/Finch-API/finch-api-kotlin/issues/302)) ([511df62](https://github.com/Finch-API/finch-api-kotlin/commit/511df62ceb53fca07d94be24bbd86372b5265a0b))
* **internal:** use constructor to deserialize json ([#303](https://github.com/Finch-API/finch-api-kotlin/issues/303)) ([040c55b](https://github.com/Finch-API/finch-api-kotlin/commit/040c55b45a79d1e327d4bb0785c1b64d4150994d))

## 2.0.0 (2024-12-19)

Full Changelog: [v1.13.0...v2.0.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.13.0...v2.0.0)

### ⚠ BREAKING CHANGES

* **client:** numeric enum member type ([#283](https://github.com/Finch-API/finch-api-kotlin/issues/283))

### Features

* **api:** api update ([#281](https://github.com/Finch-API/finch-api-kotlin/issues/281)) ([7312af9](https://github.com/Finch-API/finch-api-kotlin/commit/7312af979a060c0be68609edc79b4beb3e585320))
* **api:** api update ([#282](https://github.com/Finch-API/finch-api-kotlin/issues/282)) ([e69c17b](https://github.com/Finch-API/finch-api-kotlin/commit/e69c17b98e316b46a5bbffadc2fe01a75e6901d6))
* **api:** api update ([#291](https://github.com/Finch-API/finch-api-kotlin/issues/291)) ([f475cda](https://github.com/Finch-API/finch-api-kotlin/commit/f475cdafd9a99707049aca51605f0ad73c8615c8))
* **api:** api update ([#295](https://github.com/Finch-API/finch-api-kotlin/issues/295)) ([0cab1cf](https://github.com/Finch-API/finch-api-kotlin/commit/0cab1cf160031c9f23d2e08a3db5c1844e24b100))


### Bug Fixes

* **client:** numeric enum member type ([#283](https://github.com/Finch-API/finch-api-kotlin/issues/283)) ([fc2c7b1](https://github.com/Finch-API/finch-api-kotlin/commit/fc2c7b14eb243c59f9074aee114d37a1252fde7a))


### Chores

* **docs:** add example project ([#299](https://github.com/Finch-API/finch-api-kotlin/issues/299)) ([1edf6a7](https://github.com/Finch-API/finch-api-kotlin/commit/1edf6a7678e6ed4757ec3c814ef3c1cb23fee286))
* **docs:** update readme ([#298](https://github.com/Finch-API/finch-api-kotlin/issues/298)) ([0add28f](https://github.com/Finch-API/finch-api-kotlin/commit/0add28f2c18b392feae53bac3196dbb338c43dba))
* **internal:** codegen related update ([#279](https://github.com/Finch-API/finch-api-kotlin/issues/279)) ([d452c47](https://github.com/Finch-API/finch-api-kotlin/commit/d452c47a35484d4b507ca48e66cf3d0957b86f58))
* **internal:** codegen related update ([#288](https://github.com/Finch-API/finch-api-kotlin/issues/288)) ([88f2494](https://github.com/Finch-API/finch-api-kotlin/commit/88f249416d434bbe6ef53d331860f7fb3ef36aeb))
* **internal:** remove unused and expand used wildcard imports ([#292](https://github.com/Finch-API/finch-api-kotlin/issues/292)) ([5c75886](https://github.com/Finch-API/finch-api-kotlin/commit/5c7588674a5bd66e21d96976b097d9a427bea5af))
* **internal:** remove unused and expand used wildcard imports ([#294](https://github.com/Finch-API/finch-api-kotlin/issues/294)) ([ff489d1](https://github.com/Finch-API/finch-api-kotlin/commit/ff489d1fb004c6869d248fc1fc9c69a4395e823f))
* **internal:** remove unused imports ([#287](https://github.com/Finch-API/finch-api-kotlin/issues/287)) ([0d53a33](https://github.com/Finch-API/finch-api-kotlin/commit/0d53a33a5d6388d7b9905da7986c01f130d38901))
* **test:** remove unused imports ([#289](https://github.com/Finch-API/finch-api-kotlin/issues/289)) ([b6a2588](https://github.com/Finch-API/finch-api-kotlin/commit/b6a25884f9ce242c4748548d5d3343de33e7660e))
* **test:** use `JsonValue` instead of `JsonString` ([#290](https://github.com/Finch-API/finch-api-kotlin/issues/290)) ([2bbd395](https://github.com/Finch-API/finch-api-kotlin/commit/2bbd39574118f00a70bd36e3653b11d0267db3a1))
* update example values in tests and docs ([#284](https://github.com/Finch-API/finch-api-kotlin/issues/284)) ([afdc50b](https://github.com/Finch-API/finch-api-kotlin/commit/afdc50b76c04464aec4648dc19c508c3ca5ccfc7))
* update parameter examples in tests and docs ([#297](https://github.com/Finch-API/finch-api-kotlin/issues/297)) ([c2b350e](https://github.com/Finch-API/finch-api-kotlin/commit/c2b350ec208409b0a2ac06895e2599f6ec96132f))


### Styles

* **internal:** make enum value definitions less verbose ([#285](https://github.com/Finch-API/finch-api-kotlin/issues/285)) ([f63f9ae](https://github.com/Finch-API/finch-api-kotlin/commit/f63f9ae3bea9a36a9e7940dc5b0fa1d938d1eaaf))
* **internal:** move enum identity methods to bottom of class ([#286](https://github.com/Finch-API/finch-api-kotlin/issues/286)) ([76b11a6](https://github.com/Finch-API/finch-api-kotlin/commit/76b11a6b7321ab137c173c9066ceb631d929647f))

## 1.13.0 (2024-11-27)

Full Changelog: [v1.12.1...v1.13.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.12.1...v1.13.0)

### Features

* **api:** api update ([#277](https://github.com/Finch-API/finch-api-kotlin/issues/277)) ([1bec0f7](https://github.com/Finch-API/finch-api-kotlin/commit/1bec0f7d6509cb6eeddb7c7ab5a0d340ff03eafc))
* derive gpg release key's id via gpg itself ([#276](https://github.com/Finch-API/finch-api-kotlin/issues/276)) ([1d906a7](https://github.com/Finch-API/finch-api-kotlin/commit/1d906a73715f0fc9d6ca62fa261711b3d9be4cab))


### Bug Fixes

* remove reference to removed deps 'guava' ([9935b97](https://github.com/Finch-API/finch-api-kotlin/commit/9935b971d1b719d2e4b1a99e49d1cf2d3253bb7f))


### Chores

* **internal:** codegen related update ([#272](https://github.com/Finch-API/finch-api-kotlin/issues/272)) ([d19ffaa](https://github.com/Finch-API/finch-api-kotlin/commit/d19ffaad26b2982daa7d9a32b855da1761b265d1))
* **internal:** update example values ([#274](https://github.com/Finch-API/finch-api-kotlin/issues/274)) ([5f56afa](https://github.com/Finch-API/finch-api-kotlin/commit/5f56afa28f1b3d98f037ac2641ab254dc21dcaae))
* publish to maven central portal ([#275](https://github.com/Finch-API/finch-api-kotlin/issues/275)) ([51ee512](https://github.com/Finch-API/finch-api-kotlin/commit/51ee5127661be6b46480d204c8c8dd4788f30b37))

## 1.12.1 (2024-11-21)

Full Changelog: [v1.12.0...v1.12.1](https://github.com/Finch-API/finch-api-kotlin/compare/v1.12.0...v1.12.1)

### Chores

* **internal:** codegen related update ([#270](https://github.com/Finch-API/finch-api-kotlin/issues/270)) ([2e97a6e](https://github.com/Finch-API/finch-api-kotlin/commit/2e97a6e5df0d62930833ff84fe613dcfd819a242))
* **internal:** version bump ([#268](https://github.com/Finch-API/finch-api-kotlin/issues/268)) ([10a744a](https://github.com/Finch-API/finch-api-kotlin/commit/10a744ada2a2ac57a02ed14371602af34104f941))

## 1.12.0 (2024-11-19)

Full Changelog: [v1.11.0...v1.12.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.11.0...v1.12.0)

### Features

* **api:** api update ([#265](https://github.com/Finch-API/finch-api-kotlin/issues/265)) ([48f5d98](https://github.com/Finch-API/finch-api-kotlin/commit/48f5d9829e13dbe3561d9e3ce7ed0e346d8de5cc))


### Chores

* rebuild project due to codegen change ([#261](https://github.com/Finch-API/finch-api-kotlin/issues/261)) ([2f0254b](https://github.com/Finch-API/finch-api-kotlin/commit/2f0254b65cd322e09494d55eb99f311d8b099b27))
* rebuild project due to codegen change ([#264](https://github.com/Finch-API/finch-api-kotlin/issues/264)) ([0d19b44](https://github.com/Finch-API/finch-api-kotlin/commit/0d19b44da53da385b507ec4b4d811292d34ff278))
* rebuild project due to codegen change ([#266](https://github.com/Finch-API/finch-api-kotlin/issues/266)) ([9a8b47b](https://github.com/Finch-API/finch-api-kotlin/commit/9a8b47b794c2f2a1b09ebe3ec88dfdaef2f7b601))

## 1.11.0 (2024-11-01)

Full Changelog: [v1.10.0...v1.11.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.10.0...v1.11.0)

### Features

* **api:** updates ([abe3067](https://github.com/Finch-API/finch-api-kotlin/commit/abe3067632e75ac46f8e9186695a365793cd83c2))

## 1.10.0 (2024-11-01)

Full Changelog: [v1.9.0...v1.10.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.9.0...v1.10.0)

### Features

* **api:** api update ([#255](https://github.com/Finch-API/finch-api-kotlin/issues/255)) ([616a711](https://github.com/Finch-API/finch-api-kotlin/commit/616a711a1c4e6bea263efa468cf26976a5f0c85d))

## 1.9.0 (2024-10-25)

Full Changelog: [v1.8.0...v1.9.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.8.0...v1.9.0)

### Features

* **api:** api update ([#248](https://github.com/Finch-API/finch-api-kotlin/issues/248)) ([049c24f](https://github.com/Finch-API/finch-api-kotlin/commit/049c24fc806c8a639adce58d065e56e025d688b9))
* **api:** api update ([#250](https://github.com/Finch-API/finch-api-kotlin/issues/250)) ([25a9189](https://github.com/Finch-API/finch-api-kotlin/commit/25a918988798810961ec5d728ddf69c33eb6a5b6))


### Chores

* **internal:** version bump ([#252](https://github.com/Finch-API/finch-api-kotlin/issues/252)) ([9b8e32c](https://github.com/Finch-API/finch-api-kotlin/commit/9b8e32c6a8b2cf8ea36533866673a2ebe6818b19))

## 1.8.0 (2024-10-10)

Full Changelog: [v1.7.0...v1.8.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.7.0...v1.8.0)

### Features

* **api:** api update ([#246](https://github.com/Finch-API/finch-api-kotlin/issues/246)) ([841cf13](https://github.com/Finch-API/finch-api-kotlin/commit/841cf132d575f2696e7e5cd3f1298067c9c46276))

## 1.7.0 (2024-10-03)

Full Changelog: [v1.6.0...v1.7.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.6.0...v1.7.0)

### Features

* **api:** api update ([#243](https://github.com/Finch-API/finch-api-kotlin/issues/243)) ([ef16a72](https://github.com/Finch-API/finch-api-kotlin/commit/ef16a72491bd46779f06962668645c754daece38))

## 1.6.0 (2024-10-02)

Full Changelog: [v1.5.0...v1.6.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.5.0...v1.6.0)

### Features

* **api:** manual updates ([#236](https://github.com/Finch-API/finch-api-kotlin/issues/236)) ([d426098](https://github.com/Finch-API/finch-api-kotlin/commit/d4260985f9048934d88da81981b37e20f75197db))
* **api:** manual updates ([#237](https://github.com/Finch-API/finch-api-kotlin/issues/237)) ([b3aac6e](https://github.com/Finch-API/finch-api-kotlin/commit/b3aac6ed0e557721f066e82c02bfcfbb8f8dd753))


### Chores

* **internal:** codegen related update ([#233](https://github.com/Finch-API/finch-api-kotlin/issues/233)) ([357e8bc](https://github.com/Finch-API/finch-api-kotlin/commit/357e8bc94bc1d7b96c4268af0e6292071bc87ed2))
* **internal:** codegen related update ([#238](https://github.com/Finch-API/finch-api-kotlin/issues/238)) ([7588c55](https://github.com/Finch-API/finch-api-kotlin/commit/7588c5557243a4b5936d456c87848cc6539f9651))
* **internal:** fix test ([57e3cae](https://github.com/Finch-API/finch-api-kotlin/commit/57e3caef3c5e64495d2fc55d4340f87e5c406654))
* **internal:** skip failing tests ([#235](https://github.com/Finch-API/finch-api-kotlin/issues/235)) ([83b4ce3](https://github.com/Finch-API/finch-api-kotlin/commit/83b4ce3f859e5c3f5ee3934bc44744c9ae2e7de7))

## 1.5.0 (2024-09-20)

Full Changelog: [v1.4.0...v1.5.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.4.0...v1.5.0)

### Features

* **api:** OpenAPI spec update via Stainless API ([#232](https://github.com/Finch-API/finch-api-kotlin/issues/232)) ([47ba4be](https://github.com/Finch-API/finch-api-kotlin/commit/47ba4be971218e8528a5a463c47fbb2c509bcbfc))
* **client:** added structured fields to errors ([#231](https://github.com/Finch-API/finch-api-kotlin/issues/231)) ([4bc25cd](https://github.com/Finch-API/finch-api-kotlin/commit/4bc25cd96f71ec21db0a5698db1ea4515baa3ec6))


### Documentation

* adjust additional properties example ([#229](https://github.com/Finch-API/finch-api-kotlin/issues/229)) ([aea4600](https://github.com/Finch-API/finch-api-kotlin/commit/aea4600cacb6161bbd4e4c73229f67c226342c39))

## 1.4.0 (2024-09-03)

Full Changelog: [v1.3.0...v1.4.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.3.0...v1.4.0)

### Features

* **api:** OpenAPI spec update via Stainless API ([#226](https://github.com/Finch-API/finch-api-kotlin/issues/226)) ([113b0f3](https://github.com/Finch-API/finch-api-kotlin/commit/113b0f3a632b88c896b1dc351569c6e8563cfa1f))

## 1.3.0 (2024-08-30)

Full Changelog: [v1.2.1...v1.3.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.2.1...v1.3.0)

### Features

* **api:** OpenAPI spec update via Stainless API ([#223](https://github.com/Finch-API/finch-api-kotlin/issues/223)) ([dd32700](https://github.com/Finch-API/finch-api-kotlin/commit/dd32700521f6ae121b469cf1aff7935b5f070bc4))


### Chores

* consistent string literal escaping ([#221](https://github.com/Finch-API/finch-api-kotlin/issues/221)) ([fad5753](https://github.com/Finch-API/finch-api-kotlin/commit/fad5753829f85c2fa7a204ca3d44523676fdaecc))
* **internal:** codegen related update ([#224](https://github.com/Finch-API/finch-api-kotlin/issues/224)) ([25ad562](https://github.com/Finch-API/finch-api-kotlin/commit/25ad562ae94ba92f011b735d738e3cdf339bd3f1))

## 1.2.1 (2024-08-28)

Full Changelog: [v1.2.0...v1.2.1](https://github.com/Finch-API/finch-api-kotlin/compare/v1.2.0...v1.2.1)

### Chores

* **internal:** codegen related update ([#218](https://github.com/Finch-API/finch-api-kotlin/issues/218)) ([21b0627](https://github.com/Finch-API/finch-api-kotlin/commit/21b062766f2ce27575126066459cd25316263b26))

## 1.2.0 (2024-08-28)

Full Changelog: [v1.1.0...v1.2.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.1.0...v1.2.0)

### Features

* chore: update reviewers for new teams ([#215](https://github.com/Finch-API/finch-api-kotlin/issues/215)) ([8a43d76](https://github.com/Finch-API/finch-api-kotlin/commit/8a43d76aae6e5cccb597872947ab135d04c8dfd6))

## 1.1.0 (2024-08-13)

Full Changelog: [v1.0.1...v1.1.0](https://github.com/Finch-API/finch-api-kotlin/compare/v1.0.1...v1.1.0)

### Features

* **api:** update via SDK Studio ([#212](https://github.com/Finch-API/finch-api-kotlin/issues/212)) ([b579fc0](https://github.com/Finch-API/finch-api-kotlin/commit/b579fc0371d1a953144cca9ea0c468d8c6b71062))

## 1.0.1 (2024-08-09)

Full Changelog: [v1.0.0...v1.0.1](https://github.com/Finch-API/finch-api-kotlin/compare/v1.0.0...v1.0.1)

### Chores

* **ci:** bump prism mock server version ([#210](https://github.com/Finch-API/finch-api-kotlin/issues/210)) ([b5b4cfd](https://github.com/Finch-API/finch-api-kotlin/commit/b5b4cfd94076dd64b9ce5e8ad12de727ef663cee))

## 1.0.0 (2024-08-01)

Full Changelog: [v0.29.0...v1.0.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.29.0...v1.0.0)

### Chores

* 1.0.0 stable release ([#207](https://github.com/Finch-API/finch-api-kotlin/issues/207)) ([da02d80](https://github.com/Finch-API/finch-api-kotlin/commit/da02d80a60836ea3ed5b3f816ac2343bafa0bca5))
* stainless release ([#209](https://github.com/Finch-API/finch-api-kotlin/issues/209)) ([d9b82cc](https://github.com/Finch-API/finch-api-kotlin/commit/d9b82cc3ce7b8313585566c7e932f1857ab0429a))

## 0.29.0 (2024-07-30)

Full Changelog: [v0.28.0...v0.29.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.28.0...v0.29.0)

### Features

* **client:** deprecate getAccessToken in favor of client.accessTokens().create() ([#204](https://github.com/Finch-API/finch-api-kotlin/issues/204)) ([183fc5b](https://github.com/Finch-API/finch-api-kotlin/commit/183fc5bad556156c51db97c6076534cd19e5f3ea))


### Chores

* **ci:** run tests in CI ([#206](https://github.com/Finch-API/finch-api-kotlin/issues/206)) ([95788d5](https://github.com/Finch-API/finch-api-kotlin/commit/95788d5df4ec911a0ed3064815555ef01ed1ae9e))

## 0.28.0 (2024-07-30)

Full Changelog: [v0.27.1...v0.28.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.27.1...v0.28.0)

### Features

* **client:** improve binary return values ([#202](https://github.com/Finch-API/finch-api-kotlin/issues/202)) ([4a86cc7](https://github.com/Finch-API/finch-api-kotlin/commit/4a86cc72b088d63c78233aad308438e978a95801))


### Bug Fixes

* **client:** add missing API fields to GetAccessTokenResponse ([22406ee](https://github.com/Finch-API/finch-api-kotlin/commit/22406ee6231a7407bafc0672e42c6cd23450505b))

## 0.27.1 (2024-07-29)

Full Changelog: [v0.27.0...v0.27.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.27.0...v0.27.1)

### Bug Fixes

* **client:** GetAccessTokenResponse was incorrectly expecting property 'accessToken' instead of 'access_token' ([#198](https://github.com/Finch-API/finch-api-kotlin/issues/198)) ([10b76af](https://github.com/Finch-API/finch-api-kotlin/commit/10b76afa28f299eda9620643981bbbabd20693ee))

## 0.27.0 (2024-07-26)

Full Changelog: [v0.26.1...v0.27.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.26.1...v0.27.0)

### Features

* **api:** add 'payment frequencies' and 'pay group ids' to payment model ([#196](https://github.com/Finch-API/finch-api-kotlin/issues/196)) ([5513919](https://github.com/Finch-API/finch-api-kotlin/commit/551391973d782bf6f6b94020ee75072a1de04cc6))

## 0.26.1 (2024-07-24)

Full Changelog: [v0.26.0...v0.26.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.26.0...v0.26.1)

### Bug Fixes

* **api:** mark redirect_uri as optional for getAccessToken helper ([#195](https://github.com/Finch-API/finch-api-kotlin/issues/195)) ([44e9f69](https://github.com/Finch-API/finch-api-kotlin/commit/44e9f69dbecd7d60791ce066e1a0fbdb5aeb8be6))


### Chores

* **tests:** update prism version ([#193](https://github.com/Finch-API/finch-api-kotlin/issues/193)) ([303ff54](https://github.com/Finch-API/finch-api-kotlin/commit/303ff54424dd71b437f7a65fbf840c1ead26b372))

## 0.26.0 (2024-07-19)

Full Changelog: [v0.25.4...v0.26.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.25.4...v0.26.0)

### ⚠ BREAKING CHANGES

* **api:** authentication method type is an enum, not a plain string ([#190](https://github.com/Finch-API/finch-api-kotlin/issues/190))

### Bug Fixes

* **api:** authentication method type is an enum, not a plain string ([#190](https://github.com/Finch-API/finch-api-kotlin/issues/190)) ([cef8537](https://github.com/Finch-API/finch-api-kotlin/commit/cef8537eb21e9b83d8448d07c37411b0d85fd869))


### Chores

* **ci:** limit release doctor target branches ([#191](https://github.com/Finch-API/finch-api-kotlin/issues/191)) ([ec23e75](https://github.com/Finch-API/finch-api-kotlin/commit/ec23e75552c195d7ee37e19bd29faa6d2f855b7d))
* **docs:** improve docstrings ([#192](https://github.com/Finch-API/finch-api-kotlin/issues/192)) ([6ad3c92](https://github.com/Finch-API/finch-api-kotlin/commit/6ad3c923c8541ea3a7442fc11ecd6623b736f057))
* **internal:** codegen related update ([#187](https://github.com/Finch-API/finch-api-kotlin/issues/187)) ([4ab7fb0](https://github.com/Finch-API/finch-api-kotlin/commit/4ab7fb05828f605e80c7579bc1bc75047e491f8c))

## 0.25.4 (2024-07-16)

Full Changelog: [v0.25.3...v0.25.4](https://github.com/Finch-API/finch-api-kotlin/compare/v0.25.3...v0.25.4)

### Bug Fixes

* **api:** remove unused fields ([#182](https://github.com/Finch-API/finch-api-kotlin/issues/182)) ([1ee675e](https://github.com/Finch-API/finch-api-kotlin/commit/1ee675ed6396142697a87b7b8437db6bd43da96c))
* undo accidental deletion ([#186](https://github.com/Finch-API/finch-api-kotlin/issues/186)) ([f290048](https://github.com/Finch-API/finch-api-kotlin/commit/f290048902a84bc3d46c63951bd6dd615966509d))


### Chores

* **docs:** minor update to formatting of API link in README ([#185](https://github.com/Finch-API/finch-api-kotlin/issues/185)) ([eba7cd2](https://github.com/Finch-API/finch-api-kotlin/commit/eba7cd2d84c6c8ce5fd09d93f889882c1e1c67dc))

## 0.25.3 (2024-07-11)

Full Changelog: [v0.25.2...v0.25.3](https://github.com/Finch-API/finch-api-kotlin/compare/v0.25.2...v0.25.3)

### Chores

* **ci:** also run workflows for PRs targeting `next` ([#180](https://github.com/Finch-API/finch-api-kotlin/issues/180)) ([fd15b84](https://github.com/Finch-API/finch-api-kotlin/commit/fd15b841120bc0a5f0ee5e6a769608ee14fad291))
* **docs:** document minimum Java version (Java 8) in README ([#178](https://github.com/Finch-API/finch-api-kotlin/issues/178)) ([448f290](https://github.com/Finch-API/finch-api-kotlin/commit/448f290a868165bc1680241997c3d984144050e9))


### Documentation

* **examples:** update example values ([#181](https://github.com/Finch-API/finch-api-kotlin/issues/181)) ([52745f5](https://github.com/Finch-API/finch-api-kotlin/commit/52745f5a04e512b41fcc3b633df96d4c915418c1))

## 0.25.2 (2024-07-01)

Full Changelog: [v0.25.1...v0.25.2](https://github.com/Finch-API/finch-api-kotlin/compare/v0.25.1...v0.25.2)

### Chores

* sync openapi spec ([#175](https://github.com/Finch-API/finch-api-kotlin/issues/175)) ([3def5ca](https://github.com/Finch-API/finch-api-kotlin/commit/3def5cac1009082d4f480bc202db3aff02ecc6ec))

## 0.25.1 (2024-06-28)

Full Changelog: [v0.25.0...v0.25.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.25.0...v0.25.1)

### Chores

* gitignore test server logs ([#173](https://github.com/Finch-API/finch-api-kotlin/issues/173)) ([bcd7c44](https://github.com/Finch-API/finch-api-kotlin/commit/bcd7c44cbee1c681c267f24c7c6dbf87eec00a11))

## 0.25.0 (2024-06-17)

Full Changelog: [v0.24.1...v0.25.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.24.1...v0.25.0)

### Features

* **client:** add support for `putQueryParam` on `ClientOptions` ([#171](https://github.com/Finch-API/finch-api-kotlin/issues/171)) ([01625b2](https://github.com/Finch-API/finch-api-kotlin/commit/01625b28fedbdf3e0161f82c57db879d5235486d))

## 0.24.1 (2024-06-07)

Full Changelog: [v0.24.0...v0.24.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.24.0...v0.24.1)

### Bug Fixes

* rename pay groups endpoint ([#168](https://github.com/Finch-API/finch-api-kotlin/issues/168)) ([2d427a5](https://github.com/Finch-API/finch-api-kotlin/commit/2d427a598486c1858e8f040ae59c68d214858618))

## 0.24.0 (2024-06-06)

Full Changelog: [v0.23.1...v0.24.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.23.1...v0.24.0)

### Features

* **api:** updates ([#165](https://github.com/Finch-API/finch-api-kotlin/issues/165)) ([317ffba](https://github.com/Finch-API/finch-api-kotlin/commit/317ffba95e2b0d77b999408bbb756ff6d4938f6d))

## 0.23.1 (2024-05-29)

Full Changelog: [v0.23.0...v0.23.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.23.0...v0.23.1)

### Chores

* **internal:** add dev scripts ([#162](https://github.com/Finch-API/finch-api-kotlin/issues/162)) ([b689c73](https://github.com/Finch-API/finch-api-kotlin/commit/b689c7327748feac7b3eb961fdba525631f549b0))


### Documentation

* **examples:** fix example snippets ([cc67da4](https://github.com/Finch-API/finch-api-kotlin/commit/cc67da44f87ae5df02c8adc37a078012dcb8b122))

## 0.23.0 (2024-05-14)

Full Changelog: [v0.22.7...v0.23.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.22.7...v0.23.0)

### Features

* propagate resource description field from stainless config to SDK docs ([#150](https://github.com/Finch-API/finch-api-kotlin/issues/150)) ([037749f](https://github.com/Finch-API/finch-api-kotlin/commit/037749fe0d97f5ae505788ad82a5c02796be7c4e))


### Bug Fixes

* **api:** correct authentication methods type ([#155](https://github.com/Finch-API/finch-api-kotlin/issues/155)) ([bd1f0d2](https://github.com/Finch-API/finch-api-kotlin/commit/bd1f0d289ac421fe3e7e501f88c1995914e1d16e))


### Chores

* **docs:** add SECURITY.md ([#152](https://github.com/Finch-API/finch-api-kotlin/issues/152)) ([701749c](https://github.com/Finch-API/finch-api-kotlin/commit/701749cca7ab7887492e8b2a54ebf6e34e21b471))
* **internal:** add scripts-to-rule-them-all ([#157](https://github.com/Finch-API/finch-api-kotlin/issues/157)) ([de0f222](https://github.com/Finch-API/finch-api-kotlin/commit/de0f22264e60c64d61c997405dac71aad654a499))
* **internal:** minor updates ([#154](https://github.com/Finch-API/finch-api-kotlin/issues/154)) ([be91a55](https://github.com/Finch-API/finch-api-kotlin/commit/be91a55dbf0d7ebe48b81f989561d549bf5ef860))
* **tests:** update client ID example value ([#156](https://github.com/Finch-API/finch-api-kotlin/issues/156)) ([7e21749](https://github.com/Finch-API/finch-api-kotlin/commit/7e2174934a600375ffc6b1a11e75ffe435ef1947))

## 0.22.7 (2024-05-01)

Full Changelog: [v0.22.6...v0.22.7](https://github.com/Finch-API/finch-api-kotlin/compare/v0.22.6...v0.22.7)

### Chores

* **internal:** add scripts/mock ([#146](https://github.com/Finch-API/finch-api-kotlin/issues/146)) ([13fa391](https://github.com/Finch-API/finch-api-kotlin/commit/13fa391da9a8be04938f28ac339e25af5d12227a))
* **internal:** bump mock server version to ~5.8.0 ([#148](https://github.com/Finch-API/finch-api-kotlin/issues/148)) ([a7fe62e](https://github.com/Finch-API/finch-api-kotlin/commit/a7fe62ef5020902de4456fe172ed66f7aa6aba9c))

## 0.22.6 (2024-04-30)

Full Changelog: [v0.22.5...v0.22.6](https://github.com/Finch-API/finch-api-kotlin/compare/v0.22.5...v0.22.6)

### Chores

* **internal:** add link to openapi spec ([#144](https://github.com/Finch-API/finch-api-kotlin/issues/144)) ([265fb01](https://github.com/Finch-API/finch-api-kotlin/commit/265fb01d2b900fb386b4fc70a4290b2962a65425))

## 0.22.5 (2024-04-29)

Full Changelog: [v0.22.4...v0.22.5](https://github.com/Finch-API/finch-api-kotlin/compare/v0.22.4...v0.22.5)

### Bug Fixes

* **internal:** escape characters for POM description in gradle publish ([#142](https://github.com/Finch-API/finch-api-kotlin/issues/142)) ([26224e0](https://github.com/Finch-API/finch-api-kotlin/commit/26224e0825288cdf9c1494f9f082b04ed2460208))

## 0.22.4 (2024-04-25)

Full Changelog: [v0.22.3...v0.22.4](https://github.com/Finch-API/finch-api-kotlin/compare/v0.22.3...v0.22.4)

### Documentation

* clarify behavior around employee_size ([#140](https://github.com/Finch-API/finch-api-kotlin/issues/140)) ([d28f696](https://github.com/Finch-API/finch-api-kotlin/commit/d28f6960de5efcdd51e923427bc4b91393c082e5))

## 0.22.3 (2024-04-24)

Full Changelog: [v0.22.2...v0.22.3](https://github.com/Finch-API/finch-api-kotlin/compare/v0.22.2...v0.22.3)

### Chores

* **internal:** use actions/checkout@v4 for codeflow ([#138](https://github.com/Finch-API/finch-api-kotlin/issues/138)) ([1e3d0bc](https://github.com/Finch-API/finch-api-kotlin/commit/1e3d0bcfd1c3419c68c80be143f34c710485759d))

## 0.22.2 (2024-04-23)

Full Changelog: [v0.22.1...v0.22.2](https://github.com/Finch-API/finch-api-kotlin/compare/v0.22.1...v0.22.2)

### Chores

* **internal:** gradlew v8.7, use gradle task config avoidance APIs ([#136](https://github.com/Finch-API/finch-api-kotlin/issues/136)) ([92bde04](https://github.com/Finch-API/finch-api-kotlin/commit/92bde0415807d12896b5bbb35080613e0b96d9bf))

## 0.22.1 (2024-04-21)

Full Changelog: [v0.22.0...v0.22.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.22.0...v0.22.1)

### Chores

* **ci:** validate Gradle wrapper ([#134](https://github.com/Finch-API/finch-api-kotlin/issues/134)) ([c379f73](https://github.com/Finch-API/finch-api-kotlin/commit/c379f736b0872d32652d32ca4a6ab8d484db5921))

## 0.22.0 (2024-04-16)

Full Changelog: [v0.21.0...v0.22.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.21.0...v0.22.0)

### Features

* **api:** updates ([#131](https://github.com/Finch-API/finch-api-kotlin/issues/131)) ([735a11f](https://github.com/Finch-API/finch-api-kotlin/commit/735a11f336ce51e1850b2593b2987ca922470534))
* **client:** implement support for multipart/form-data body requests ([#129](https://github.com/Finch-API/finch-api-kotlin/issues/129)) ([e5dc24a](https://github.com/Finch-API/finch-api-kotlin/commit/e5dc24aba10ae04ca05f04267c9ab11a49f1abf9))


### Chores

* **internal:** formatting ([#132](https://github.com/Finch-API/finch-api-kotlin/issues/132)) ([dc09782](https://github.com/Finch-API/finch-api-kotlin/commit/dc09782fbf809819c3f0145ddd18aca0d11f5554))


### Build System

* configure UTF-8 locale in devcontainer ([#133](https://github.com/Finch-API/finch-api-kotlin/issues/133)) ([4cb138a](https://github.com/Finch-API/finch-api-kotlin/commit/4cb138aeca971d87b614e9b13f6c62a3ff9b53aa))

## 0.21.0 (2024-04-09)

Full Changelog: [v0.20.1...v0.21.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.20.1...v0.21.0)

### Features

* **api:** updates ([#126](https://github.com/Finch-API/finch-api-kotlin/issues/126)) ([843a6de](https://github.com/Finch-API/finch-api-kotlin/commit/843a6debd6b853c2828a877087d9d14b505584b0))


### Chores

* **tests:** import wiremock.client.WireMock.put ([#128](https://github.com/Finch-API/finch-api-kotlin/issues/128)) ([d6c852b](https://github.com/Finch-API/finch-api-kotlin/commit/d6c852b2253930a57ecad6c29a3bc2877e2059e8))

## 0.20.1 (2024-04-04)

Full Changelog: [v0.20.0...v0.20.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.20.0...v0.20.1)

### Chores

* **api:** improve descriptions ([#124](https://github.com/Finch-API/finch-api-kotlin/issues/124)) ([425d262](https://github.com/Finch-API/finch-api-kotlin/commit/425d262121b2eba259e1d7a929250ef7f8ab68cf))

## 0.20.0 (2024-04-03)

Full Changelog: [v0.19.1...v0.20.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.19.1...v0.20.0)

### Features

* **client:** add support for top-level array body params ([#120](https://github.com/Finch-API/finch-api-kotlin/issues/120)) ([3efe064](https://github.com/Finch-API/finch-api-kotlin/commit/3efe064ca7e27b1f73fd40f08e2acd1c7d9ffa18))


### Chores

* **deps:** update jackson to v2.14.3 ([#118](https://github.com/Finch-API/finch-api-kotlin/issues/118)) ([d772b92](https://github.com/Finch-API/finch-api-kotlin/commit/d772b9241340d570bc61a6b9bb375e03206eaa1a))
* **deps:** update junit5 to v5.9.3 ([#122](https://github.com/Finch-API/finch-api-kotlin/issues/122)) ([95c1341](https://github.com/Finch-API/finch-api-kotlin/commit/95c13416b1f8af353fd3f22f94c480a736026b3e))
* **deps:** update kotlin-gradle-plugin to v1.9.23 ([#121](https://github.com/Finch-API/finch-api-kotlin/issues/121)) ([18f10af](https://github.com/Finch-API/finch-api-kotlin/commit/18f10af7afdb2f945da52d2d685dcd48d946bea4))
* **deps:** update kotlinx-coroutines-core to v1.8.0 ([#123](https://github.com/Finch-API/finch-api-kotlin/issues/123)) ([c6da004](https://github.com/Finch-API/finch-api-kotlin/commit/c6da004aef63f211f5d5606d2845ba77ad8288e1))

## 0.19.1 (2024-03-27)

Full Changelog: [v0.19.0...v0.19.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.19.0...v0.19.1)

### Bug Fixes

* handle nullable values inside of arrays ([#116](https://github.com/Finch-API/finch-api-kotlin/issues/116)) ([344e654](https://github.com/Finch-API/finch-api-kotlin/commit/344e6541a646e18e295a4ac84f0515c71524ebf1))


### Chores

* revert temporary commit ([1b18b7a](https://github.com/Finch-API/finch-api-kotlin/commit/1b18b7a1d5b81048fbe10afe8af6ba8ca2ca6dcb))
* temporary commit ([#117](https://github.com/Finch-API/finch-api-kotlin/issues/117)) ([af1d6fc](https://github.com/Finch-API/finch-api-kotlin/commit/af1d6fce782f7de5394bff7989cafec9f56a57ae))


### Documentation

* **readme:** consistent use of sentence case in headings ([#114](https://github.com/Finch-API/finch-api-kotlin/issues/114)) ([2328d09](https://github.com/Finch-API/finch-api-kotlin/commit/2328d093b51f628dafb5cd7dc61b538e30e56071))

## 0.19.0 (2024-03-13)

Full Changelog: [v0.18.3...v0.19.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.18.3...v0.19.0)

### Features

* add HttpRequestBody.contentLength() ([#112](https://github.com/Finch-API/finch-api-kotlin/issues/112)) ([1a20e88](https://github.com/Finch-API/finch-api-kotlin/commit/1a20e88f22a3b82f79896d800f47519a747978fb))

## 0.18.3 (2024-03-05)

Full Changelog: [v0.18.2...v0.18.3](https://github.com/Finch-API/finch-api-kotlin/compare/v0.18.2...v0.18.3)

### Chores

* add api.md ([#111](https://github.com/Finch-API/finch-api-kotlin/issues/111)) ([0806ef4](https://github.com/Finch-API/finch-api-kotlin/commit/0806ef4b506527a529439fd55fe1397b6e5d431e))
* remove internal-only field ([#109](https://github.com/Finch-API/finch-api-kotlin/issues/109)) ([303cb06](https://github.com/Finch-API/finch-api-kotlin/commit/303cb0601d3b175e6d3daa7c09d70c368da292e8))

## 0.18.2 (2024-03-04)

Full Changelog: [v0.18.1...v0.18.2](https://github.com/Finch-API/finch-api-kotlin/compare/v0.18.1...v0.18.2)

### Documentation

* update some doc strings ([#107](https://github.com/Finch-API/finch-api-kotlin/issues/107)) ([0d96d17](https://github.com/Finch-API/finch-api-kotlin/commit/0d96d17cfc9133cbfa7e3c342c5d42cb8828d529))

## 0.18.1 (2024-03-04)

Full Changelog: [v0.18.0...v0.18.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.18.0...v0.18.1)

### Chores

* update some doc strings ([#105](https://github.com/Finch-API/finch-api-kotlin/issues/105)) ([bd15f83](https://github.com/Finch-API/finch-api-kotlin/commit/bd15f8369a69858b48860576720dbd13b9c43e88))

## 0.18.0 (2024-02-28)

Full Changelog: [v0.17.1...v0.18.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.17.1...v0.18.0)

### Features

* **api:** make redirect_uri optional ([#103](https://github.com/Finch-API/finch-api-kotlin/issues/103)) ([71a974b](https://github.com/Finch-API/finch-api-kotlin/commit/71a974b80115407af60ea27ba3af518fe23fd718))
* **api:** remove deprecated `deduction` from docstring ([#104](https://github.com/Finch-API/finch-api-kotlin/issues/104)) ([3e52454](https://github.com/Finch-API/finch-api-kotlin/commit/3e5245423849ccb203a23728cfd6d376c3fba174))


### Chores

* **ci:** update actions/setup-java action to v4 ([#97](https://github.com/Finch-API/finch-api-kotlin/issues/97)) ([c678f4d](https://github.com/Finch-API/finch-api-kotlin/commit/c678f4d7365dbe24dc706cad6052ebead3ad8c97))
* **internal:** update deps ([#95](https://github.com/Finch-API/finch-api-kotlin/issues/95)) ([7dd20bf](https://github.com/Finch-API/finch-api-kotlin/commit/7dd20bfa5606408dd251ee541dec832fa1c316db))
* update dependency com.diffplug.spotless:spotless-plugin-gradle to v6.25.0 ([#99](https://github.com/Finch-API/finch-api-kotlin/issues/99)) ([9782649](https://github.com/Finch-API/finch-api-kotlin/commit/9782649b34757cade5a6a67f39056cc4d57031fe))
* update dependency com.github.tomakehurst:wiremock-jre8 to v2.35.2 ([#102](https://github.com/Finch-API/finch-api-kotlin/issues/102)) ([0420f22](https://github.com/Finch-API/finch-api-kotlin/commit/0420f223cdd89464d611d8ea2ccb6d24ae40edc9))
* update dependency com.google.guava:guava to v33 ([#100](https://github.com/Finch-API/finch-api-kotlin/issues/100)) ([2fccb42](https://github.com/Finch-API/finch-api-kotlin/commit/2fccb4283d85a4e17e8e261d81b9e2f3fded1246))
* update dependency com.squareup.okhttp3:okhttp to v4.12.0 ([#98](https://github.com/Finch-API/finch-api-kotlin/issues/98)) ([a8ba672](https://github.com/Finch-API/finch-api-kotlin/commit/a8ba672817d8d084f9eb99b795ab63ee4e864bce))
* update dependency org.apache.httpcomponents.client5:httpclient5 to v5.3.1 ([#96](https://github.com/Finch-API/finch-api-kotlin/issues/96)) ([160547c](https://github.com/Finch-API/finch-api-kotlin/commit/160547cae88f3f7aca67485a983255f46f720fbb))
* update dependency org.assertj:assertj-core to v3.25.3 ([#93](https://github.com/Finch-API/finch-api-kotlin/issues/93)) ([58405ff](https://github.com/Finch-API/finch-api-kotlin/commit/58405ff4ebabf5431f2c63587c8d25c0e79ddd1b))
* update dependency org.assertj:assertj-guava to v3.25.3 ([#94](https://github.com/Finch-API/finch-api-kotlin/issues/94)) ([977b2d2](https://github.com/Finch-API/finch-api-kotlin/commit/977b2d281f45c13685f6d2a38c3e3dad70a2c43b))
* update dependency org.slf4j:slf4j-simple to v1.7.36 ([#91](https://github.com/Finch-API/finch-api-kotlin/issues/91)) ([be1c65a](https://github.com/Finch-API/finch-api-kotlin/commit/be1c65a952fb21a341156d2e96914bf2383703d3))
* update dependency org.slf4j:slf4j-simple to v2 ([#101](https://github.com/Finch-API/finch-api-kotlin/issues/101)) ([c831fb3](https://github.com/Finch-API/finch-api-kotlin/commit/c831fb39e119e36c087ab240b350e121fa3d7a84))

## 0.17.1 (2024-02-22)

Full Changelog: [v0.17.0...v0.17.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.17.0...v0.17.1)

### Chores

* update dependency org.apache.httpcomponents.core5:httpcore5 to v5.2.4 ([#89](https://github.com/Finch-API/finch-api-kotlin/issues/89)) ([56316e4](https://github.com/Finch-API/finch-api-kotlin/commit/56316e406b5fbea88a4cfb3a423c2a4f4073202e))

## 0.17.0 (2024-02-20)

Full Changelog: [v0.16.0...v0.17.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.16.0...v0.17.0)

### Features

* **api:** create new sandbox job ([#88](https://github.com/Finch-API/finch-api-kotlin/issues/88)) ([92080d1](https://github.com/Finch-API/finch-api-kotlin/commit/92080d17bf3c9e23bad30ad8c06706da2a13fced))


### Chores

* **internal:** refactor release environment script ([#85](https://github.com/Finch-API/finch-api-kotlin/issues/85)) ([faa2a00](https://github.com/Finch-API/finch-api-kotlin/commit/faa2a00960ba3070e4e658d9e7cf34351e34f6ef))

## 0.16.0 (2024-02-02)

Full Changelog: [v0.15.2...v0.16.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.15.2...v0.16.0)

### Features

* **api:** create access token reads client opts if not provided ([#83](https://github.com/Finch-API/finch-api-kotlin/issues/83)) ([4f732c1](https://github.com/Finch-API/finch-api-kotlin/commit/4f732c1a0edc2d97b2845065eb0ca98f23ae8525))


### Bug Fixes

* **pagination:** correct hasNextPage check ([#81](https://github.com/Finch-API/finch-api-kotlin/issues/81)) ([d39149b](https://github.com/Finch-API/finch-api-kotlin/commit/d39149bb61581db9b6fdae5f2bf9d71880f5e43e))


### Chores

* **interal:** make link to api.md relative ([#84](https://github.com/Finch-API/finch-api-kotlin/issues/84)) ([9b52b78](https://github.com/Finch-API/finch-api-kotlin/commit/9b52b7886dff96aedd2768a58b2c493eeb803f58))

## 0.15.2 (2024-01-30)

Full Changelog: [v0.15.1...v0.15.2](https://github.com/Finch-API/finch-api-kotlin/compare/v0.15.1...v0.15.2)

### Chores

* **internal:** support pre-release versioning ([#79](https://github.com/Finch-API/finch-api-kotlin/issues/79)) ([0887da9](https://github.com/Finch-API/finch-api-kotlin/commit/0887da96777aeba800a7a87cd8ed6dc70223b0f6))

## 0.15.1 (2024-01-29)

Full Changelog: [v0.15.0...v0.15.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.15.0...v0.15.1)

### Bug Fixes

* **api:** fix authentication_type enum ([#76](https://github.com/Finch-API/finch-api-kotlin/issues/76)) ([dcc1a37](https://github.com/Finch-API/finch-api-kotlin/commit/dcc1a37b5d4000d60f15e7805c7e9a8f13adf86f))
* **api:** update `employer_size` parameter to `employee_size` ([#78](https://github.com/Finch-API/finch-api-kotlin/issues/78)) ([a6e3dd9](https://github.com/Finch-API/finch-api-kotlin/commit/a6e3dd9e9c987993db16d970e4ac84c28babb92d))

## 0.15.0 (2024-01-18)

Full Changelog: [v0.14.0...v0.15.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.14.0...v0.15.0)

### Features

* **api:** add employer_contributions field ([#75](https://github.com/Finch-API/finch-api-kotlin/issues/75)) ([4243525](https://github.com/Finch-API/finch-api-kotlin/commit/4243525367d92d91362c88be91840c1c9ff122e1))


### Chores

* **ci:** rely on Stainless GitHub App for releases ([#74](https://github.com/Finch-API/finch-api-kotlin/issues/74)) ([825eca2](https://github.com/Finch-API/finch-api-kotlin/commit/825eca2770aeae31f021ac3e741135a35392603a))
* **internal:** speculative retry-after-ms support ([#72](https://github.com/Finch-API/finch-api-kotlin/issues/72)) ([b7fbb9a](https://github.com/Finch-API/finch-api-kotlin/commit/b7fbb9aed5066de445204e235b233f8dba659e90))

## 0.14.0 (2024-01-12)

Full Changelog: [v0.13.0...v0.14.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.13.0...v0.14.0)

### Features

* **webhooks:** add types to the `unwrap` method ([#69](https://github.com/Finch-API/finch-api-kotlin/issues/69)) ([69cc98f](https://github.com/Finch-API/finch-api-kotlin/commit/69cc98fa2b5a666bbfc5163dd2f2604efbb17ea9))


### Documentation

* **readme:** improve api reference ([#71](https://github.com/Finch-API/finch-api-kotlin/issues/71)) ([4bd255f](https://github.com/Finch-API/finch-api-kotlin/commit/4bd255f3885a7ff5fa34e3a43467e74d3766cd04))

## 0.13.0 (2024-01-11)

Full Changelog: [v0.12.0...v0.13.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.12.0...v0.13.0)

### Features

* **client:** hook up sandbox auth ([#68](https://github.com/Finch-API/finch-api-kotlin/issues/68)) ([822710c](https://github.com/Finch-API/finch-api-kotlin/commit/822710cb82a2e20d2114e6afbf076c55a4920a00))
* remove redundant endpoint, add sandbox client options (not yet used) ([#67](https://github.com/Finch-API/finch-api-kotlin/issues/67)) ([ab01b16](https://github.com/Finch-API/finch-api-kotlin/commit/ab01b16b81f2be80c5b2080d5e42e87507aa5988))


### Chores

* **internal:** rename unreleased connection status type ([#65](https://github.com/Finch-API/finch-api-kotlin/issues/65)) ([7c99a67](https://github.com/Finch-API/finch-api-kotlin/commit/7c99a679d5e263a9d3fcd7ef8b214cf9e4bf3589))

## 0.12.0 (2024-01-09)

Full Changelog: [v0.11.1...v0.12.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.11.1...v0.12.0)

### Features

* **api:** add method to create access token ([#62](https://github.com/Finch-API/finch-api-kotlin/issues/62)) ([ca4e517](https://github.com/Finch-API/finch-api-kotlin/commit/ca4e517b121a1f706ed4684d7f127b0684e7962f))
* **api:** add sandbox APIs ([#64](https://github.com/Finch-API/finch-api-kotlin/issues/64)) ([57230a5](https://github.com/Finch-API/finch-api-kotlin/commit/57230a52723ed21b6806bc7575fed23cd58ba134))


### Chores

* add .keep files for examples and custom code directories ([#63](https://github.com/Finch-API/finch-api-kotlin/issues/63)) ([01b99ed](https://github.com/Finch-API/finch-api-kotlin/commit/01b99edc0e0b2549a7ab9f626464c361610ac8e5))
* **internal:** bump license ([#60](https://github.com/Finch-API/finch-api-kotlin/issues/60)) ([968fbcb](https://github.com/Finch-API/finch-api-kotlin/commit/968fbcbb72abda3976fcac1909653137699a42f8))

## 0.11.1 (2023-12-18)

Full Changelog: [v0.11.0...v0.11.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.11.0...v0.11.1)

### Chores

* **ci:** run release workflow once per day ([#57](https://github.com/Finch-API/finch-api-kotlin/issues/57)) ([8a49238](https://github.com/Finch-API/finch-api-kotlin/commit/8a49238dbf02ed61d77f730cf8d90e838e7467d9))


### Documentation

* replace &lt;br&gt; tags with newlines ([#59](https://github.com/Finch-API/finch-api-kotlin/issues/59)) ([587129a](https://github.com/Finch-API/finch-api-kotlin/commit/587129a66fa5c1b459c97b3a96434a9836cf938d))

## 0.11.0 (2023-12-07)

Full Changelog: [v0.10.0...v0.11.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.10.0...v0.11.0)

### Features

* **api:** add `lp` tax payer type enum value ([#55](https://github.com/Finch-API/finch-api-kotlin/issues/55)) ([e009e5f](https://github.com/Finch-API/finch-api-kotlin/commit/e009e5f67b94596a051208c476b804407b67a780))

## 0.10.0 (2023-12-06)

Full Changelog: [v0.9.0...v0.10.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.9.0...v0.10.0)

### Features

* **api:** add `client_type` and `connection_type` to introspection ([#52](https://github.com/Finch-API/finch-api-kotlin/issues/52)) ([a4428ae](https://github.com/Finch-API/finch-api-kotlin/commit/a4428ae2bc6d7a239093e5129b56808dc4e8be29))

## 0.9.0 (2023-12-04)

Full Changelog: [v0.8.1...v0.9.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.8.1...v0.9.0)

### Features

* **api:** add `/jobs` endpoints ([#50](https://github.com/Finch-API/finch-api-kotlin/issues/50)) ([5aaf719](https://github.com/Finch-API/finch-api-kotlin/commit/5aaf7198dfa2bcaa9eedf0e34b200ca82a7c7836))

## 0.8.1 (2023-12-04)

Full Changelog: [v0.8.0...v0.8.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.8.0...v0.8.1)

## 0.8.0 (2023-11-21)

Full Changelog: [v0.7.0...v0.8.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.7.0...v0.8.0)

### Features

* **api:** updates ([#47](https://github.com/Finch-API/finch-api-kotlin/issues/47)) ([02a9362](https://github.com/Finch-API/finch-api-kotlin/commit/02a9362b697a271b402c49e29e3893132698497c))


### Chores

* **internal:** update stats file ([#45](https://github.com/Finch-API/finch-api-kotlin/issues/45)) ([466d371](https://github.com/Finch-API/finch-api-kotlin/commit/466d3713dc432fa3dadb6d74bc8acd48a818d43b))

## 0.7.0 (2023-11-13)

Full Changelog: [v0.6.0...v0.7.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.6.0...v0.7.0)

### Features

* **api:** updates ([#43](https://github.com/Finch-API/finch-api-kotlin/issues/43)) ([ad7dda1](https://github.com/Finch-API/finch-api-kotlin/commit/ad7dda1f55ca1da31181a9b09d0280a49fecf796))

## 0.6.0 (2023-11-08)

Full Changelog: [v0.5.0...v0.6.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.5.0...v0.6.0)

### Features

* **client:** allow binary returns ([#38](https://github.com/Finch-API/finch-api-kotlin/issues/38)) ([d6545a1](https://github.com/Finch-API/finch-api-kotlin/commit/d6545a1e467b77ba3cc752372f72f88ac449e79a))


### Chores

* **docs:** fix some typos ([#41](https://github.com/Finch-API/finch-api-kotlin/issues/41)) ([fc1b433](https://github.com/Finch-API/finch-api-kotlin/commit/fc1b433cae85ddb89cbecf25fc7fa38edf2fb307))


### Documentation

* **readme:** improve example snippets ([#40](https://github.com/Finch-API/finch-api-kotlin/issues/40)) ([1f7941a](https://github.com/Finch-API/finch-api-kotlin/commit/1f7941affc9dd3ff610c98a72a827bf48110bd81))

## 0.5.0 (2023-11-07)

Full Changelog: [v0.4.0...v0.5.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.4.0...v0.5.0)

### Features

* **client:** allow binary returns ([#38](https://github.com/Finch-API/finch-api-kotlin/issues/38)) ([d6545a1](https://github.com/Finch-API/finch-api-kotlin/commit/d6545a1e467b77ba3cc752372f72f88ac449e79a))


### Chores

* **docs:** fix some typos ([#41](https://github.com/Finch-API/finch-api-kotlin/issues/41)) ([fc1b433](https://github.com/Finch-API/finch-api-kotlin/commit/fc1b433cae85ddb89cbecf25fc7fa38edf2fb307))


### Documentation

* **readme:** improve example snippets ([#40](https://github.com/Finch-API/finch-api-kotlin/issues/40)) ([1f7941a](https://github.com/Finch-API/finch-api-kotlin/commit/1f7941affc9dd3ff610c98a72a827bf48110bd81))

## 0.4.0 (2023-10-31)

Full Changelog: [v0.3.1...v0.4.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.3.1...v0.4.0)

### Features

* **github:** include a devcontainer setup ([#36](https://github.com/Finch-API/finch-api-kotlin/issues/36)) ([1812964](https://github.com/Finch-API/finch-api-kotlin/commit/1812964d5817df17b64470ab114ae7d64700e8c2))

## 0.3.1 (2023-10-24)

Full Changelog: [v0.3.0...v0.3.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.3.0...v0.3.1)

## 0.3.0 (2023-10-24)

Full Changelog: [v0.2.1...v0.3.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.2.1...v0.3.0)

### Features

* **client:** adjust retry behavior ([#32](https://github.com/Finch-API/finch-api-kotlin/issues/32)) ([c300d79](https://github.com/Finch-API/finch-api-kotlin/commit/c300d7929c21546086afcfa3a9323357e45402e7))

## 0.2.1 (2023-10-19)

Full Changelog: [v0.2.0...v0.2.1](https://github.com/Finch-API/finch-api-kotlin/compare/v0.2.0...v0.2.1)

## 0.2.0 (2023-10-18)

Full Changelog: [v0.1.0...v0.2.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.1.0...v0.2.0)

### Features

* make webhook headers case insensitive ([#27](https://github.com/Finch-API/finch-api-kotlin/issues/27)) ([f024f71](https://github.com/Finch-API/finch-api-kotlin/commit/f024f7176bd78cc24771e23a1180feaa9be65cfc))


### Bug Fixes

* correct benfits to benefits ([#22](https://github.com/Finch-API/finch-api-kotlin/issues/22)) ([921dcbc](https://github.com/Finch-API/finch-api-kotlin/commit/921dcbcf65f2d8fe8dbdcb3a92f301a2770c16b4))


### Chores

* **internal:** minor reformatting ([#25](https://github.com/Finch-API/finch-api-kotlin/issues/25)) ([61277ac](https://github.com/Finch-API/finch-api-kotlin/commit/61277acc6080310008b4ef9bbe67a4b806439c44))
* **internal:** rearrange client arguments ([#24](https://github.com/Finch-API/finch-api-kotlin/issues/24)) ([8fa645a](https://github.com/Finch-API/finch-api-kotlin/commit/8fa645a529d3c060e15d47ef7c74242106d88676))


### Documentation

* organisation -&gt; organization (UK to US English) ([#28](https://github.com/Finch-API/finch-api-kotlin/issues/28)) ([669b99d](https://github.com/Finch-API/finch-api-kotlin/commit/669b99d0776e8d0e5dc29e699b54d1126b9ca265))

## 0.1.0 (2023-10-17)

Full Changelog: [v0.0.5...v0.1.0](https://github.com/Finch-API/finch-api-kotlin/compare/v0.0.5...v0.1.0)

### Features

* make webhook headers case insensitive ([#27](https://github.com/Finch-API/finch-api-kotlin/issues/27)) ([f024f71](https://github.com/Finch-API/finch-api-kotlin/commit/f024f7176bd78cc24771e23a1180feaa9be65cfc))


### Bug Fixes

* correct benfits to benefits ([#22](https://github.com/Finch-API/finch-api-kotlin/issues/22)) ([921dcbc](https://github.com/Finch-API/finch-api-kotlin/commit/921dcbcf65f2d8fe8dbdcb3a92f301a2770c16b4))


### Chores

* **internal:** minor reformatting ([#25](https://github.com/Finch-API/finch-api-kotlin/issues/25)) ([61277ac](https://github.com/Finch-API/finch-api-kotlin/commit/61277acc6080310008b4ef9bbe67a4b806439c44))
* **internal:** rearrange client arguments ([#24](https://github.com/Finch-API/finch-api-kotlin/issues/24)) ([8fa645a](https://github.com/Finch-API/finch-api-kotlin/commit/8fa645a529d3c060e15d47ef7c74242106d88676))


### Documentation

* organisation -&gt; organization (UK to US English) ([#28](https://github.com/Finch-API/finch-api-kotlin/issues/28)) ([669b99d](https://github.com/Finch-API/finch-api-kotlin/commit/669b99d0776e8d0e5dc29e699b54d1126b9ca265))

## 0.0.5 (2023-10-06)

Full Changelog: [v0.0.4...v0.0.5](https://github.com/finch-api/finch-api-kotlin/compare/v0.0.4...v0.0.5)

## 0.0.4 (2023-10-05)

Full Changelog: [v0.0.3...v0.0.4](https://github.com/Finch-API/finch-api-kotlin/compare/v0.0.3...v0.0.4)

### Features

* **api:** add `/forward` endpoint and other updates ([#16](https://github.com/Finch-API/finch-api-kotlin/issues/16)) ([a4838f4](https://github.com/Finch-API/finch-api-kotlin/commit/a4838f4d211477be2c8f05b5923bef84ebda5aa1))


### Chores

* **docs:** adjust some docstrings ([#17](https://github.com/Finch-API/finch-api-kotlin/issues/17)) ([49063d5](https://github.com/Finch-API/finch-api-kotlin/commit/49063d52cbd1e6d279d50c0978e235df334d6681))
* **docs:** adjust some docstrings ([#18](https://github.com/Finch-API/finch-api-kotlin/issues/18)) ([995d913](https://github.com/Finch-API/finch-api-kotlin/commit/995d91368dbb80aa9e12adb19aec8c7e6f853f4e))
* **internal:** add a top-level generated comment to each file ([#19](https://github.com/Finch-API/finch-api-kotlin/issues/19)) ([da285fa](https://github.com/Finch-API/finch-api-kotlin/commit/da285fa9a571ffea17eaf0aa752efa03f96e6f8a))

## 0.0.4 (2023-10-04)

Full Changelog: [v0.0.3...v0.0.4](https://github.com/Finch-API/finch-api-kotlin/compare/v0.0.3...v0.0.4)

### Features

* **api:** add `/forward` endpoint and other updates ([#16](https://github.com/Finch-API/finch-api-kotlin/issues/16)) ([1a2db24](https://github.com/Finch-API/finch-api-kotlin/commit/1a2db2439db6d3abce1396f3efc0c4fe5425160f))


### Chores

* **docs:** adjust some docstrings ([#17](https://github.com/Finch-API/finch-api-kotlin/issues/17)) ([20971af](https://github.com/Finch-API/finch-api-kotlin/commit/20971afeef2f285fdc500cfc070ce7fddeac0e91))
* **docs:** adjust some docstrings ([#18](https://github.com/Finch-API/finch-api-kotlin/issues/18)) ([32cb6c0](https://github.com/Finch-API/finch-api-kotlin/commit/32cb6c05f6ba56c4addcc1ff5452f55c5d28ec09))
* **internal:** add a top-level generated comment to each file ([#19](https://github.com/Finch-API/finch-api-kotlin/issues/19)) ([79a0ca0](https://github.com/Finch-API/finch-api-kotlin/commit/79a0ca0f8210a279fbea77ec89d8965397339f35))

## 0.0.3 (2023-09-25)

Full Changelog: [v0.0.2...v0.0.3](https://github.com/Finch-API/finch-api-kotlin/compare/v0.0.2...v0.0.3)

### Features

* **ci:** add reviewers ([#9](https://github.com/Finch-API/finch-api-kotlin/issues/9)) ([58af103](https://github.com/Finch-API/finch-api-kotlin/commit/58af103c8d9c793a6cc2a01dac46139d8090fe71))

## 0.0.2 (2023-09-19)

Full Changelog: [v0.0.1...v0.0.2](https://github.com/Finch-API/finch-api-kotlin/compare/v0.0.1...v0.0.2)

### Features

* **client:** retry on 408 Request Timeout ([#5](https://github.com/Finch-API/finch-api-kotlin/issues/5)) ([55f5fd6](https://github.com/Finch-API/finch-api-kotlin/commit/55f5fd6381bb2d2d02bb4b4ec31e24a45cc1da84))
* **init:** initial commit ([670bd4e](https://github.com/Finch-API/finch-api-kotlin/commit/670bd4ea3631f0537cf7df789aa2176f9580faed))


### Chores

* **api:** remove deprecated & unused ATS API ([#8](https://github.com/Finch-API/finch-api-kotlin/issues/8)) ([0b42c6c](https://github.com/Finch-API/finch-api-kotlin/commit/0b42c6c72b75c3e9f2b7542bb2866b71cb95f1fb))
