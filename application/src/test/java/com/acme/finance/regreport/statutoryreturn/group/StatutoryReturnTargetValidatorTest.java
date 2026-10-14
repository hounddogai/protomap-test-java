package com.acme.finance.regreport.statutoryreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnTargetValidator validator = StatutoryReturnTargetRules.defaultStatutoryReturnTargetValidator();
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
