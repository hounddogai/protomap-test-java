package com.acme.finance.revrec.contract.recorditem;

/** One step of the contract quota calculation. */
public interface ContractQuotaModifier {
    String describe();

    double adjust(ContractQuota item, double value);
}
