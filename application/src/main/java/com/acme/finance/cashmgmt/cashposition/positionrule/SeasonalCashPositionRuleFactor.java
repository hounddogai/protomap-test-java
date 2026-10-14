package com.acme.finance.cashmgmt.cashposition.positionrule;

/** One step of the seasonal cash position rule calculation. */
public interface SeasonalCashPositionRuleFactor {
    String describe();

    double adjust(SeasonalCashPositionRule item, double value);
}
