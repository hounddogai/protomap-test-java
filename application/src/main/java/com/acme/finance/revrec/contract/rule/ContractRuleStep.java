package com.acme.finance.revrec.contract.rule;

/** One step of the contract rule calculation. */
public interface ContractRuleStep {
    String describe();

    double adjust(ContractRule item, double value);
}
