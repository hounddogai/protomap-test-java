package com.acme.finance.revrec.contract.variance;

/** One step of the contract variance calculation. */
public interface ContractVarianceAdjuster {
    String describe();

    double adjust(ContractVariance item, double value);
}
