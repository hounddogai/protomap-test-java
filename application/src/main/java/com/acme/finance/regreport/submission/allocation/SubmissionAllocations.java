package com.acme.finance.regreport.submission.allocation;

public final class SubmissionAllocations {
    private SubmissionAllocations() {}

    /** Starts a submission allocation in status open. */
    public static SubmissionAllocation newSubmissionAllocation(String code, String title) {
        return new SubmissionAllocation(code, title, 0.0, 0, 0.0, 0, 0.0, 0, "", SubmissionAllocationStatus.OPEN);
    }
}
