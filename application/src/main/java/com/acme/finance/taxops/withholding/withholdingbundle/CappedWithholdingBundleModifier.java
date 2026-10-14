package com.acme.finance.taxops.withholding.withholdingbundle;

/** One step of the capped withholding bundle calculation. */
public interface CappedWithholdingBundleModifier {
    String describe();

    double adjust(CappedWithholdingBundle item, double value);
}
