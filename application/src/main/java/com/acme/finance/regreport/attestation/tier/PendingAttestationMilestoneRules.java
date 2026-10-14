package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public final class PendingAttestationMilestoneRules {
    private PendingAttestationMilestoneRules() {}

    public static PendingAttestationMilestoneValidator defaultPendingAttestationMilestoneValidator() {
        return new PendingAttestationMilestoneValidator(
                new ArrayList<>(List.of(
                        new PendingAttestationMilestonePinnedGuardRule(3600),
                        new PendingAttestationMilestoneAllowedExternalRefRule(new ArrayList<>(List.of("primary"))),
                        new PendingAttestationMilestoneRequiredNameRule("pending attestation milestone needs this field"),
                        new PendingAttestationMilestoneNameLengthRule(1000),
                        new PendingAttestationMilestoneRatioRangeRule(0.4, 1389.0))));
    }
}
