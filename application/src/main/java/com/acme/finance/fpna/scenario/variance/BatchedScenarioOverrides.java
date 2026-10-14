package com.acme.finance.fpna.scenario.variance;

public final class BatchedScenarioOverrides {
    private BatchedScenarioOverrides() {}

    /** Starts a batched scenario override in status requested. */
    public static BatchedScenarioOverride newBatchedScenarioOverride(String code, String name) {
        return new BatchedScenarioOverride(
                code,
                name,
                0,
                "",
                0,
                0,
                false,
                0,
                0.0,
                0,
                "",
                BatchedScenarioOverrideStatus.REQUESTED);
    }
}
