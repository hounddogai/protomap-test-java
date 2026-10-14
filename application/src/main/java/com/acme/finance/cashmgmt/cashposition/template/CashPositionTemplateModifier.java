package com.acme.finance.cashmgmt.cashposition.template;

/** One step of the cash position template calculation. */
public interface CashPositionTemplateModifier {
    String describe();

    double adjust(CashPositionTemplate item, double value);
}
