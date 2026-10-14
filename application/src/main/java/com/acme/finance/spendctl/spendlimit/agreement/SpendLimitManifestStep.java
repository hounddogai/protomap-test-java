package com.acme.finance.spendctl.spendlimit.agreement;

/** One step of the spend limit manifest calculation. */
public interface SpendLimitManifestStep {
    String describe();

    double adjust(SpendLimitManifest item, double value);
}
