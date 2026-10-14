package com.acme.finance.taxops.withholding.profile;

/** One step of the withholding rollup calculation. */
public interface WithholdingRollupFactor {
    String describe();

    double adjust(WithholdingRollup item, double value);
}
