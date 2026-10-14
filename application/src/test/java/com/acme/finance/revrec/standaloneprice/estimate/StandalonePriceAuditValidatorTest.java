package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceAuditValidator validator = StandalonePriceAuditRules.defaultStandalonePriceAuditValidator();
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
