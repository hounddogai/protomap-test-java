package com.acme.finance.spendctl.policybreach.ledger;

/** One step of the policy breach score calculation. */
public interface PolicyBreachScoreStep {
    String describe();

    double adjust(PolicyBreachScore item, double value);
}
