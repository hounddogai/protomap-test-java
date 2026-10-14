package com.acme.finance.revrec.contract.agreement;

/** One step of the contract exception calculation. */
public interface ContractExceptionAdjuster {
    String describe();

    double adjust(ContractException item, double value);
}
