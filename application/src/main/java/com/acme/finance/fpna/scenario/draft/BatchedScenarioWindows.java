package com.acme.finance.fpna.scenario.draft;

public final class BatchedScenarioWindows {
    private BatchedScenarioWindows() {}

    /** Starts a batched scenario window in status open. */
    public static BatchedScenarioWindow newBatchedScenarioWindow(String code, String label) {
        return new BatchedScenarioWindow(code, label, "", "", 0.0, "", BatchedScenarioWindowStatus.OPEN);
    }
}
