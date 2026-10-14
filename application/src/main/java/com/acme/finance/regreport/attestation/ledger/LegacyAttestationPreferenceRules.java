package com.acme.finance.regreport.attestation.ledger;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAttestationPreferenceRules {
    private LegacyAttestationPreferenceRules() {}

    public static LegacyAttestationPreferenceValidator defaultLegacyAttestationPreferenceValidator() {
        return new LegacyAttestationPreferenceValidator(
                new ArrayList<>(List.of(
                        new LegacyAttestationPreferenceRequiredCostCenterRule("legacy attestation preference needs this field"),
                        new LegacyAttestationPreferenceRequiredOwnerIdRule("legacy attestation preference needs a value"),
                        new LegacyAttestationPreferenceLabelLengthRule(120))));
    }
}
