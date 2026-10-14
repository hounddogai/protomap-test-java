package com.acme.finance.taxops.withholding.profile;

public final class WithholdingRollups {
    private WithholdingRollups() {}

    /** Starts a withholding rollup in status proposed. */
    public static WithholdingRollup newWithholdingRollup(String code, String title) {
        return new WithholdingRollup(code, title, 0.0, 0.0, "", "", WithholdingRollupStatus.PROPOSED);
    }
}
