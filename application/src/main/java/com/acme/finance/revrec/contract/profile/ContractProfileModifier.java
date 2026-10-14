package com.acme.finance.revrec.contract.profile;

/** One step of the contract profile calculation. */
public interface ContractProfileModifier {
    String describe();

    double adjust(ContractProfile item, double value);
}
