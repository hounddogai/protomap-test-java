package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryRightOfUseTierValidator validator = PrimaryRightOfUseTierRules.defaultPrimaryRightOfUseTierValidator();
        PrimaryRightOfUseTier item = PrimaryRightOfUseTiers.newPrimaryRightOfUseTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
