package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public final class DeferralRecordRules {
    private DeferralRecordRules() {}

    public static DeferralRecordValidator defaultDeferralRecordValidator() {
        return new DeferralRecordValidator(
                new ArrayList<>(List.of(
                        new DeferralRecordCodePrefixRule("OPS"),
                        new DeferralRecordCounterpartyLengthRule(32),
                        new DeferralRecordCodeLengthRule(120),
                        new DeferralRecordChannelLengthRule(80),
                        new DeferralRecordRateRangeRule(8.9, 330.9),
                        new DeferralRecordRequiredCounterpartyRule("deferral record needs a value"))));
    }
}
