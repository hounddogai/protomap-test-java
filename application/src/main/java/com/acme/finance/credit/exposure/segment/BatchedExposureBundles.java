package com.acme.finance.credit.exposure.segment;

public final class BatchedExposureBundles {
    private BatchedExposureBundles() {}

    /** Starts a batched exposure bundle in status created. */
    public static BatchedExposureBundle newBatchedExposureBundle(String code, String name) {
        return new BatchedExposureBundle(code, name, "", false, "", 0.0, BatchedExposureBundleStatus.CREATED);
    }
}
