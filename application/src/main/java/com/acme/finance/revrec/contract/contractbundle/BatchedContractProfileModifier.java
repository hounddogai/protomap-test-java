package com.acme.finance.revrec.contract.contractbundle;

/** One step of the batched contract profile calculation. */
public interface BatchedContractProfileModifier {
    String describe();

    double adjust(BatchedContractProfile item, double value);
}
