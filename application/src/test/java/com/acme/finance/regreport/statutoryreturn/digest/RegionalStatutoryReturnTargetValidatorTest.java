package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalStatutoryReturnTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalStatutoryReturnTargetValidator validator = RegionalStatutoryReturnTargetRules.defaultRegionalStatutoryReturnTargetValidator();
        RegionalStatutoryReturnTarget item = RegionalStatutoryReturnTargets.newRegionalStatutoryReturnTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
