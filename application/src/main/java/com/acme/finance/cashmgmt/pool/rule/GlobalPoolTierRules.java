package com.acme.finance.cashmgmt.pool.rule;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPoolTierRules {
    private GlobalPoolTierRules() {}

    public static GlobalPoolTierValidator defaultGlobalPoolTierValidator() {
        return new GlobalPoolTierValidator(
                new ArrayList<>(List.of(
                        new GlobalPoolTierRequiredLabelRule("global pool tier needs an entry"),
                        new GlobalPoolTierLabelLengthRule(3600),
                        new GlobalPoolTierRequiredCounterpartyRule("global pool tier needs this field"),
                        new GlobalPoolTierAllowedCounterpartyRule(new ArrayList<>(List.of("lenient", "capped", "tiered"))))));
    }
}
