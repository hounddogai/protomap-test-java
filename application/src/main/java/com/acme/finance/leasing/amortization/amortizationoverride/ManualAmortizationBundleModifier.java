package com.acme.finance.leasing.amortization.amortizationoverride;

/** One step of the manual amortization bundle calculation. */
public interface ManualAmortizationBundleModifier {
    String describe();

    double adjust(ManualAmortizationBundle item, double value);
}
