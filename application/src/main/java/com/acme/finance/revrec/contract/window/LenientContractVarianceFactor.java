package com.acme.finance.revrec.contract.window;

/** One step of the lenient contract variance calculation. */
public interface LenientContractVarianceFactor {
    String describe();

    double adjust(LenientContractVariance item, double value);
}
