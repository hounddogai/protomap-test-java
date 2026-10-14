package com.acme.finance.revrec.contract.contractagreement;

/** One step of the contract preference calculation. */
public interface ContractPreferenceModifier {
    String describe();

    double adjust(ContractPreference item, double value);
}
