package com.acme.finance.revrec.contract.allocation;

/** One step of the contract override calculation. */
public interface ContractOverrideModifier {
    String describe();

    double adjust(ContractOverride item, double value);
}
