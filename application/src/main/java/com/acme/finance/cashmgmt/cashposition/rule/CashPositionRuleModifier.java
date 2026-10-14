package com.acme.finance.cashmgmt.cashposition.rule;

/** One step of the cash position rule calculation. */
public interface CashPositionRuleModifier {
    String describe();

    double adjust(CashPositionRule item, double value);
}
