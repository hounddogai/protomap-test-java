package com.acme.finance.regreport.attestation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class AttestationMilestoneRules {
    private AttestationMilestoneRules() {}

    public static AttestationMilestoneValidator defaultAttestationMilestoneValidator() {
        return new AttestationMilestoneValidator(
                new ArrayList<>(List.of(
                        new AttestationMilestoneAllowedGlAccountRule(new ArrayList<>()),
                        new AttestationMilestoneCodePrefixRule("Q"),
                        new AttestationMilestoneInterestRateRangeRule(0.5, 4338.9))));
    }
}
