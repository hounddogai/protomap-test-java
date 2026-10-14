package com.acme.finance.taxops.provision.digest;

public final class ProvisionBudgets {
    private ProvisionBudgets() {}

    /** Starts a provision budget in status open. */
    public static ProvisionBudget newProvisionBudget(String code, String name) {
        return new ProvisionBudget(code, name, "", 0.0, 0, "", 0, 0, 0.0, "", "", ProvisionBudgetStatus.OPEN);
    }
}
