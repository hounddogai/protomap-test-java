package com.acme.finance.cashmgmt.bankstatement.batch;

/** One step of the fallback bank statement review calculation. */
public interface FallbackBankStatementReviewStep {
    String describe();

    double adjust(FallbackBankStatementReview item, double value);
}
