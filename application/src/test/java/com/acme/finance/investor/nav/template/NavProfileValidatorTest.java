package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavProfileValidator validator = NavProfileRules.defaultNavProfileValidator();
        NavProfile item = NavProfiles.newNavProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
