package com.acme.finance.taxops.withholding.withholdingrule;

/** One step of the tiered withholding rule calculation. */
public interface TieredWithholdingRuleFactor {
    String describe();

    double adjust(TieredWithholdingRule item, double value);
}
