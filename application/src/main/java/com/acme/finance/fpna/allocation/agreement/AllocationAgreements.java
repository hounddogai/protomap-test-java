package com.acme.finance.fpna.allocation.agreement;

public final class AllocationAgreements {
    private AllocationAgreements() {}

    /** Starts a allocation agreement in status proposed. */
    public static AllocationAgreement newAllocationAgreement(String code, String name) {
        return new AllocationAgreement(code, name, 0, 0, 0.0, 0.0, AllocationAgreementStatus.PROPOSED);
    }
}
