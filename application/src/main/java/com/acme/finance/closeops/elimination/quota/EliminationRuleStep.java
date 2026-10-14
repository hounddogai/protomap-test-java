package com.acme.finance.closeops.elimination.quota;

/** One step of the elimination rule calculation. */
public interface EliminationRuleStep {
    String describe();

    double adjust(EliminationRule item, double value);
}
