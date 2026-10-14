package com.acme.finance.investor.allocation.estimate;

public final class AllocationAgreements {
    private AllocationAgreements() {}

    /** Starts a allocation agreement in status idle. */
    public static AllocationAgreement newAllocationAgreement(String code, String label) {
        return new AllocationAgreement(code, label, 0, "", "", 0.0, 0, "", "", 0, AllocationAgreementStatus.IDLE);
    }
}
