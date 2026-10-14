package com.acme.finance.revrec.contract.rollup;

/** One step of the contract summary calculation. */
public interface ContractSummaryStep {
    String describe();

    double adjust(ContractSummary item, double value);
}
