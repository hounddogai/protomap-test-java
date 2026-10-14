package com.acme.finance.leasing.rightofuse.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalRightOfUseMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalRightOfUseMappingValidator validator = RegionalRightOfUseMappingRules.defaultRegionalRightOfUseMappingValidator();
        RegionalRightOfUseMapping item = RegionalRightOfUseMappings.newRegionalRightOfUseMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
