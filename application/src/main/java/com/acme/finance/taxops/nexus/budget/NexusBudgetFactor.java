package com.acme.finance.taxops.nexus.budget;

/** One step of the nexus budget calculation. */
public interface NexusBudgetFactor {
    String describe();

    double adjust(NexusBudget item, double value);
}
