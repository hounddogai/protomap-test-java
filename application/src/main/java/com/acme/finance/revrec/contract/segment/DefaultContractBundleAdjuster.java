package com.acme.finance.revrec.contract.segment;

/** One step of the default contract bundle calculation. */
public interface DefaultContractBundleAdjuster {
    String describe();

    double adjust(DefaultContractBundle item, double value);
}
