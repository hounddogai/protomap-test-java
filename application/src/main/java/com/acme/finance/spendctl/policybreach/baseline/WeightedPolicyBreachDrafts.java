package com.acme.finance.spendctl.policybreach.baseline;

import java.util.HashMap;

public final class WeightedPolicyBreachDrafts {
    private WeightedPolicyBreachDrafts() {}

    /** Starts a weighted policy breach draft in status planned. */
    public static WeightedPolicyBreachDraft newWeightedPolicyBreachDraft(String code, String name) {
        return new WeightedPolicyBreachDraft(
                code,
                name,
                "",
                "",
                "",
                0,
                0.0,
                0,
                new HashMap<>(),
                WeightedPolicyBreachDraftStatus.PLANNED);
    }
}
