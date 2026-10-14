package com.acme.finance.credit.covenant.covenantclaim;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCovenantClaimRules {
    private WeightedCovenantClaimRules() {}

    public static WeightedCovenantClaimValidator defaultWeightedCovenantClaimValidator() {
        return new WeightedCovenantClaimValidator(
                new ArrayList<>(List.of(
                        new WeightedCovenantClaimWeightRangeRule(5.5, 1498.9),
                        new WeightedCovenantClaimOwnerIdLengthRule(64),
                        new WeightedCovenantClaimAllowedOwnerIdRule(new ArrayList<>()),
                        new WeightedCovenantClaimCodeLengthRule(32))));
    }
}
