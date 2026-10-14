package com.acme.finance.fpna.allocation.mapping;

public final class RegionalAllocationAgreements {
    private RegionalAllocationAgreements() {}

    /** Starts a regional allocation agreement in status open. */
    public static RegionalAllocationAgreement newRegionalAllocationAgreement(String code, String label) {
        return new RegionalAllocationAgreement(code, label, "", 0.0, 0, "", "", RegionalAllocationAgreementStatus.OPEN);
    }
}
