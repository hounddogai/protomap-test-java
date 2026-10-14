package com.acme.finance.taxops.taxreturn.draft;

/** One step of the batched tax return group calculation. */
public interface BatchedTaxReturnGroupModifier {
    String describe();

    double adjust(BatchedTaxReturnGroup item, double value);
}
