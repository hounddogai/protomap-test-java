package com.acme.finance.closeops.consolidation.target;

public final class ConsolidationAgreements {
    private ConsolidationAgreements() {}

    /** Starts a consolidation agreement in status planned. */
    public static ConsolidationAgreement newConsolidationAgreement(String code, String label) {
        return new ConsolidationAgreement(code, label, 0, 0, "", 0.0, 0, "", ConsolidationAgreementStatus.PLANNED);
    }
}
