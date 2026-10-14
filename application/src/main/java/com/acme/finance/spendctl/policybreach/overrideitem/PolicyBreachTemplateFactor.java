package com.acme.finance.spendctl.policybreach.overrideitem;

/** One step of the policy breach template calculation. */
public interface PolicyBreachTemplateFactor {
    String describe();

    double adjust(PolicyBreachTemplate item, double value);
}
