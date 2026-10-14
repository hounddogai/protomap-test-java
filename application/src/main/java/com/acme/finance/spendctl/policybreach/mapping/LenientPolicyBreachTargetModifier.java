package com.acme.finance.spendctl.policybreach.mapping;

/** One step of the lenient policy breach target calculation. */
public interface LenientPolicyBreachTargetModifier {
    String describe();

    double adjust(LenientPolicyBreachTarget item, double value);
}
