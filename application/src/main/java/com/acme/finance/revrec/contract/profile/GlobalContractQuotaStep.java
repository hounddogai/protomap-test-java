package com.acme.finance.revrec.contract.profile;

/** One step of the global contract quota calculation. */
public interface GlobalContractQuotaStep {
    String describe();

    double adjust(GlobalContractQuota item, double value);
}
