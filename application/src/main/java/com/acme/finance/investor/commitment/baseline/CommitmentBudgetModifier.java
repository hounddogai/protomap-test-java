package com.acme.finance.investor.commitment.baseline;

/** One step of the commitment budget calculation. */
public interface CommitmentBudgetModifier {
    String describe();

    double adjust(CommitmentBudget item, double value);
}
