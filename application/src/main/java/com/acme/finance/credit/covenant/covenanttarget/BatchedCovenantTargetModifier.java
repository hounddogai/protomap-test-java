package com.acme.finance.credit.covenant.covenanttarget;

/** One step of the batched covenant target calculation. */
public interface BatchedCovenantTargetModifier {
    String describe();

    double adjust(BatchedCovenantTarget item, double value);
}
