package com.acme.finance.revrec.contract.ledger;

/** One step of the primary contract request calculation. */
public interface PrimaryContractRequestFactor {
    String describe();

    double adjust(PrimaryContractRequest item, double value);
}
