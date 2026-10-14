package com.acme.finance.closeops.consolidation.agreement;

/** One step of the pending consolidation agreement calculation. */
public interface PendingConsolidationAgreementFactor {
    String describe();

    double adjust(PendingConsolidationAgreement item, double value);
}
