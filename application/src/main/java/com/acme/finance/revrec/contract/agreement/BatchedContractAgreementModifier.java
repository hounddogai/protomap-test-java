package com.acme.finance.revrec.contract.agreement;

/** One step of the batched contract agreement calculation. */
public interface BatchedContractAgreementModifier {
    String describe();

    double adjust(BatchedContractAgreement item, double value);
}
