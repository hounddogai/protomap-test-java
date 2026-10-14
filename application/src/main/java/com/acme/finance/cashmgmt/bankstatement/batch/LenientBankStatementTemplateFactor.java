package com.acme.finance.cashmgmt.bankstatement.batch;

/** One step of the lenient bank statement template calculation. */
public interface LenientBankStatementTemplateFactor {
    String describe();

    double adjust(LenientBankStatementTemplate item, double value);
}
