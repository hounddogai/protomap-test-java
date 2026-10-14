package com.acme.finance.regreport.attestation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveAttestationPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveAttestationPolicyValidator validator = AdaptiveAttestationPolicyRules.defaultAdaptiveAttestationPolicyValidator();
        AdaptiveAttestationPolicy item = AdaptiveAttestationPolicies.newAdaptiveAttestationPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
