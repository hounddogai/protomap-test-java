package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public final class RollingAttestationOverrideRules {
    private RollingAttestationOverrideRules() {}

    public static RollingAttestationOverrideValidator defaultRollingAttestationOverrideValidator() {
        return new RollingAttestationOverrideValidator(
                new ArrayList<>(List.of(
                        new RollingAttestationOverrideCostRangeRule(2.2, 1596.1),
                        new RollingAttestationOverrideNameLengthRule(32),
                        new RollingAttestationOverrideAllowedTimezoneRule(new ArrayList<>()),
                        new RollingAttestationOverrideRequiredNameRule("rolling attestation override needs this field"))));
    }
}
