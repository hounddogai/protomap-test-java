package com.acme.finance.spendctl.policybreach.recorditem;

public final class BatchedPolicyBreachManifests {
    private BatchedPolicyBreachManifests() {}

    /** Starts a batched policy breach manifest in status open. */
    public static BatchedPolicyBreachManifest newBatchedPolicyBreachManifest(String code, String name) {
        return new BatchedPolicyBreachManifest(
                code,
                name,
                "",
                0.0,
                0,
                0.0,
                0,
                0.0,
                "",
                "",
                "",
                BatchedPolicyBreachManifestStatus.OPEN);
    }
}
