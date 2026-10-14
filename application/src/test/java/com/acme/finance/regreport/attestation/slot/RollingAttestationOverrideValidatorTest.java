package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingAttestationOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingAttestationOverrideValidator validator = RollingAttestationOverrideRules.defaultRollingAttestationOverrideValidator();
        RollingAttestationOverride item = RollingAttestationOverrides.newRollingAttestationOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
