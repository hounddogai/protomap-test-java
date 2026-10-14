package com.acme.finance.cashmgmt.bankstatement.entry;

/** One step of the bank statement template calculation. */
public interface BankStatementTemplateModifier {
    String describe();

    double adjust(BankStatementTemplate item, double value);
}
