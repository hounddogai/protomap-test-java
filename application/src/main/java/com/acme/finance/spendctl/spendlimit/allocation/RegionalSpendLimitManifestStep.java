package com.acme.finance.spendctl.spendlimit.allocation;

/** One step of the regional spend limit manifest calculation. */
public interface RegionalSpendLimitManifestStep {
    String describe();

    double adjust(RegionalSpendLimitManifest item, double value);
}
