package com.acme.finance.revrec.contract.contractagreement;

/** One step of the rolling contract agreement calculation. */
public interface RollingContractAgreementModifier {
    String describe();

    double adjust(RollingContractAgreement item, double value);
}
