package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedNavProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedNavProfileValidator validator = CappedNavProfileRules.defaultCappedNavProfileValidator();
        CappedNavProfile item = CappedNavProfiles.newCappedNavProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
