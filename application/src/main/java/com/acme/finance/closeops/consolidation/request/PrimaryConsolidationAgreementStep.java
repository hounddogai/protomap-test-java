package com.acme.finance.closeops.consolidation.request;

/** One step of the primary consolidation agreement calculation. */
public interface PrimaryConsolidationAgreementStep {
    String describe();

    double adjust(PrimaryConsolidationAgreement item, double value);
}
