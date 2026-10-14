package com.acme.finance.revrec.contract.agreement;

/** One step of the contract agreement calculation. */
public interface ContractAgreementAdjuster {
    String describe();

    double adjust(ContractAgreement item, double value);
}
