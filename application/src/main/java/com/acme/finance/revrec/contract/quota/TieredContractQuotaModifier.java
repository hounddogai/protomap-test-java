package com.acme.finance.revrec.contract.quota;

/** One step of the tiered contract quota calculation. */
public interface TieredContractQuotaModifier {
    String describe();

    double adjust(TieredContractQuota item, double value);
}
