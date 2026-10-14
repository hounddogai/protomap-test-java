package com.acme.finance.taxops.provision.digest;

/** One step of the provision budget calculation. */
public interface ProvisionBudgetFactor {
    String describe();

    double adjust(ProvisionBudget item, double value);
}
