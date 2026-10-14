package com.acme.finance.regreport.submission.request;

public final class FallbackSubmissionBatches {
    private FallbackSubmissionBatches() {}

    /** Starts a fallback submission batch in status planned. */
    public static FallbackSubmissionBatch newFallbackSubmissionBatch(String code, String label) {
        return new FallbackSubmissionBatch(code, label, "", "", "", 0, 0, 0, FallbackSubmissionBatchStatus.PLANNED);
    }
}
