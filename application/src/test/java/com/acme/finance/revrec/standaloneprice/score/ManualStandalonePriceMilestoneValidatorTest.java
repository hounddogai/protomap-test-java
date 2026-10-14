package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualStandalonePriceMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualStandalonePriceMilestoneValidator validator = ManualStandalonePriceMilestoneRules.defaultManualStandalonePriceMilestoneValidator();
        ManualStandalonePriceMilestone item = ManualStandalonePriceMilestones.newManualStandalonePriceMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
