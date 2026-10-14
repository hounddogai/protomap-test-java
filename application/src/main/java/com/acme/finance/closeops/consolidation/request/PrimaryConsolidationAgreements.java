package com.acme.finance.closeops.consolidation.request;

import java.util.HashMap;

public final class PrimaryConsolidationAgreements {
    private PrimaryConsolidationAgreements() {}

    /** Starts a primary consolidation agreement in status proposed. */
    public static PrimaryConsolidationAgreement newPrimaryConsolidationAgreement(String code, String title) {
        return new PrimaryConsolidationAgreement(
                code,
                title,
                0,
                new HashMap<>(),
                0.0,
                "",
                false,
                PrimaryConsolidationAgreementStatus.PROPOSED);
    }
}
