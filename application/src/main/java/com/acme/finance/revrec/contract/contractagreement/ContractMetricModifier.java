package com.acme.finance.revrec.contract.contractagreement;

/** One step of the contract metric calculation. */
public interface ContractMetricModifier {
    String describe();

    double adjust(ContractMetric item, double value);
}
