package com.acme.finance.revrec.contract.quota;

/** One step of the default contract group calculation. */
public interface DefaultContractGroupModifier {
    String describe();

    double adjust(DefaultContractGroup item, double value);
}
