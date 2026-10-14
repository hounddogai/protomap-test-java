package com.acme.finance.cashmgmt.cashposition.rule;

/** One step of the cash position agreement calculation. */
public interface CashPositionAgreementModifier {
    String describe();

    double adjust(CashPositionAgreement item, double value);
}
