package com.acme.finance.leasing.rightofuse.draft;

public final class BatchedRightOfUseDrafts {
    private BatchedRightOfUseDrafts() {}

    /** Starts a batched right of use draft in status planned. */
    public static BatchedRightOfUseDraft newBatchedRightOfUseDraft(String code, String title) {
        return new BatchedRightOfUseDraft(code, title, 0, "", "", BatchedRightOfUseDraftStatus.PLANNED);
    }
}
