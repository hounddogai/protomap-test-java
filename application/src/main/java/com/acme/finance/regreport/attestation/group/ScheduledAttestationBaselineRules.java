package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledAttestationBaselineRules {
    private ScheduledAttestationBaselineRules() {}

    public static ScheduledAttestationBaselineValidator defaultScheduledAttestationBaselineValidator() {
        return new ScheduledAttestationBaselineValidator(
                new ArrayList<>(List.of(
                        new ScheduledAttestationBaselineGraceDaysRangeRule(86400, 86400),
                        new ScheduledAttestationBaselineRequiredTitleRule("scheduled attestation baseline needs an entry"),
                        new ScheduledAttestationBaselineRequiredLabelRule("scheduled attestation baseline needs a value"),
                        new ScheduledAttestationBaselineRequiredCodeRule("scheduled attestation baseline needs this field"))));
    }
}
