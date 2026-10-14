package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class AttestationPlanRules {
    private AttestationPlanRules() {}

    public static AttestationPlanValidator defaultAttestationPlanValidator() {
        return new AttestationPlanValidator(
                new ArrayList<>(List.of(
                        new AttestationPlanCodePrefixRule("ACM"),
                        new AttestationPlanCodeLengthRule(16),
                        new AttestationPlanRequiredNameRule("attestation plan needs this field"),
                        new AttestationPlanNameLengthRule(1000),
                        new AttestationPlanBatchSizeRangeRule(80, 80))));
    }
}
