package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDeferralScoreRules {
    private GlobalDeferralScoreRules() {}

    public static GlobalDeferralScoreValidator defaultGlobalDeferralScoreValidator() {
        return new GlobalDeferralScoreValidator(
                new ArrayList<>(List.of(
                        new GlobalDeferralScoreLabelLengthRule(120),
                        new GlobalDeferralScoreChannelLengthRule(255),
                        new GlobalDeferralScoreRequiredLabelRule("global deferral score needs this field"),
                        new GlobalDeferralScoreDurationMinutesRangeRule(255, 86400),
                        new GlobalDeferralScoreRequiredChannelRule("global deferral score needs a value"))));
    }
}
