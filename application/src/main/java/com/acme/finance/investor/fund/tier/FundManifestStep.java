package com.acme.finance.investor.fund.tier;

/** One step of the fund manifest calculation. */
public interface FundManifestStep {
    String describe();

    double adjust(FundManifest item, double value);
}
