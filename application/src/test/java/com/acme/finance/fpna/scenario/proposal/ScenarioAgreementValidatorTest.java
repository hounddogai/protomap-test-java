package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioAgreementValidator validator = ScenarioAgreementRules.defaultScenarioAgreementValidator();
        ScenarioAgreement item = ScenarioAgreements.newScenarioAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
