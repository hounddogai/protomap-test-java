package com.acme.finance.credit.limitbreach.breachgroup;

/** One step of the tiered limit breach group calculation. */
public interface TieredLimitBreachGroupModifier {
    String describe();

    double adjust(TieredLimitBreachGroup item, double value);
}
