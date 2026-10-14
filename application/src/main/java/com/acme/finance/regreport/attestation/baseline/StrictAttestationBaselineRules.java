package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public final class StrictAttestationBaselineRules {
    private StrictAttestationBaselineRules() {}

    public static StrictAttestationBaselineValidator defaultStrictAttestationBaselineValidator() {
        return new StrictAttestationBaselineValidator(
                new ArrayList<>(List.of(
                        new StrictAttestationBaselineAllowedUnitRule(new ArrayList<>(List.of("fallback", "legacy"))),
                        new StrictAttestationBaselineCodeLengthRule(1000),
                        new StrictAttestationBaselineNameLengthRule(32))));
    }
}
