package com.acme.finance.taxops.nexus.budget;

public final class NexusBudgets {
    private NexusBudgets() {}

    /** Starts a nexus budget in status requested. */
    public static NexusBudget newNexusBudget(String code, String label) {
        return new NexusBudget(code, label, 0.0, 0, 0, false, NexusBudgetStatus.REQUESTED);
    }
}
