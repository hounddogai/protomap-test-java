package com.acme.finance.leasing.rightofuse.digest;

public final class RegionalRightOfUseBudgets {
    private RegionalRightOfUseBudgets() {}

    /** Starts a regional right of use budget in status planned. */
    public static RegionalRightOfUseBudget newRegionalRightOfUseBudget(String code, String name) {
        return new RegionalRightOfUseBudget(
                code,
                name,
                "",
                0,
                0,
                "",
                0.0,
                false,
                0.0,
                RegionalRightOfUseBudgetStatus.PLANNED);
    }
}
