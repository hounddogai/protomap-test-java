package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public final class AttestationRuleRules {
    private AttestationRuleRules() {}

    public static AttestationRuleValidator defaultAttestationRuleValidator() {
        return new AttestationRuleValidator(
                new ArrayList<>(List.of(
                        new AttestationRuleRequiredCodeRule("attestation rule needs this field"),
                        new AttestationRuleCodeLengthRule(1000),
                        new AttestationRuleRequiredTimezoneRule("attestation rule needs an entry"),
                        new AttestationRuleRequiredGlAccountRule("attestation rule needs an entry"),
                        new AttestationRuleNameLengthRule(16),
                        new AttestationRuleMinimumRangeRule(7.8, 3013.1))));
    }
}
