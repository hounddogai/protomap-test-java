package com.acme.finance.closeops.elimination.eliminationpolicy;

/** One step of the batched elimination policy calculation. */
public interface BatchedEliminationPolicyModifier {
    String describe();

    double adjust(BatchedEliminationPolicy item, double value);
}
