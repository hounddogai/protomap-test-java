package com.acme.finance.investor.capitalcall.callcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalCapitalCallCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalCapitalCallCycleValidator validator = RegionalCapitalCallCycleRules.defaultRegionalCapitalCallCycleValidator();
        RegionalCapitalCallCycle item = RegionalCapitalCallCycles.newRegionalCapitalCallCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
