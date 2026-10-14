package com.acme.finance.regreport.statutoryreturn.claim;

/** One step of the batched statutory return claim calculation. */
public interface BatchedStatutoryReturnClaimAdjuster {
    String describe();

    double adjust(BatchedStatutoryReturnClaim item, double value);
}
