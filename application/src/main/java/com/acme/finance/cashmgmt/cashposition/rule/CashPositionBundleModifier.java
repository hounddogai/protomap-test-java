package com.acme.finance.cashmgmt.cashposition.rule;

/** One step of the cash position bundle calculation. */
public interface CashPositionBundleModifier {
    String describe();

    double adjust(CashPositionBundle item, double value);
}
