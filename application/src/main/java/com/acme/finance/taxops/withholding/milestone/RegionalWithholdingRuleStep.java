package com.acme.finance.taxops.withholding.milestone;

/** One step of the regional withholding rule calculation. */
public interface RegionalWithholdingRuleStep {
    String describe();

    double adjust(RegionalWithholdingRule item, double value);
}
