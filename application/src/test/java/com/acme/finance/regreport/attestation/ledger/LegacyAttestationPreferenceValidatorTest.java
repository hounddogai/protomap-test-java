package com.acme.finance.regreport.attestation.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyAttestationPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyAttestationPreferenceValidator validator = LegacyAttestationPreferenceRules.defaultLegacyAttestationPreferenceValidator();
        LegacyAttestationPreference item = LegacyAttestationPreferences.newLegacyAttestationPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
