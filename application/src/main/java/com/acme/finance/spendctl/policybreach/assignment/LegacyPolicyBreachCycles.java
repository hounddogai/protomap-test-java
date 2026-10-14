package com.acme.finance.spendctl.policybreach.assignment;

public final class LegacyPolicyBreachCycles {
    private LegacyPolicyBreachCycles() {}

    /** Starts a legacy policy breach cycle in status planned. */
    public static LegacyPolicyBreachCycle newLegacyPolicyBreachCycle(String code, String title) {
        return new LegacyPolicyBreachCycle(
                code,
                title,
                0,
                0.0,
                0,
                0,
                "",
                "",
                0.0,
                "",
                "",
                LegacyPolicyBreachCycleStatus.PLANNED);
    }
}
