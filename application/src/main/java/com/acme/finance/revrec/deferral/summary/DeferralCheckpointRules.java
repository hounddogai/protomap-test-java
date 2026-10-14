package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.List;

public final class DeferralCheckpointRules {
    private DeferralCheckpointRules() {}

    public static DeferralCheckpointValidator defaultDeferralCheckpointValidator() {
        return new DeferralCheckpointValidator(
                new ArrayList<>(List.of(
                        new DeferralCheckpointRequiredCounterpartyRule("deferral checkpoint needs this field"),
                        new DeferralCheckpointRevisionRangeRule(1000, 86400),
                        new DeferralCheckpointChecksumLengthRule(64))));
    }
}
