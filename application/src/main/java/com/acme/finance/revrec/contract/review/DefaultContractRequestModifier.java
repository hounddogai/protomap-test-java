package com.acme.finance.revrec.contract.review;

/** One step of the default contract request calculation. */
public interface DefaultContractRequestModifier {
    String describe();

    double adjust(DefaultContractRequest item, double value);
}
