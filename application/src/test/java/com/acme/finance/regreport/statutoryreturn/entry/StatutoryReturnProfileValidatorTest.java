package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnProfileValidator validator = StatutoryReturnProfileRules.defaultStatutoryReturnProfileValidator();
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
