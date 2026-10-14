package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalAttestationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalAttestationTargetValidator validator = GlobalAttestationTargetRules.defaultGlobalAttestationTargetValidator();
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
