package com.acme.finance.revrec.contract.contractbundle;

/** One step of the batched contract bundle calculation. */
public interface BatchedContractBundleFactor {
    String describe();

    double adjust(BatchedContractBundle item, double value);
}
