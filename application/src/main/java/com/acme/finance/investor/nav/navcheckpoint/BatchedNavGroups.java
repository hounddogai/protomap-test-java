package com.acme.finance.investor.nav.navcheckpoint;

public final class BatchedNavGroups {
    private BatchedNavGroups() {}

    /** Starts a batched nav group in status planned. */
    public static BatchedNavGroup newBatchedNavGroup(String code, String title) {
        return new BatchedNavGroup(code, title, "", "", false, 0.0, false, BatchedNavGroupStatus.PLANNED);
    }
}
