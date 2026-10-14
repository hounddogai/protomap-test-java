package com.acme.finance.taxops.withholding.baseline;

/** One step of the withholding baseline calculation. */
public interface WithholdingBaselineFactor {
    String describe();

    double adjust(WithholdingBaseline item, double value);
}
