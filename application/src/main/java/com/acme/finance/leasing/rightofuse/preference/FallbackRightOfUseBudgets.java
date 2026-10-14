package com.acme.finance.leasing.rightofuse.preference;

public final class FallbackRightOfUseBudgets {
    private FallbackRightOfUseBudgets() {}

    /** Starts a fallback right of use budget in status planned. */
    public static FallbackRightOfUseBudget newFallbackRightOfUseBudget(String code, String label) {
        return new FallbackRightOfUseBudget(code, label, "", 0.0, 0.0, 0.0, FallbackRightOfUseBudgetStatus.PLANNED);
    }
}
