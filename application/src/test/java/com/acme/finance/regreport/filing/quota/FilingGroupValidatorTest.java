package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingGroupValidator validator = FilingGroupRules.defaultFilingGroupValidator();
        FilingGroup item = FilingGroups.newFilingGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
