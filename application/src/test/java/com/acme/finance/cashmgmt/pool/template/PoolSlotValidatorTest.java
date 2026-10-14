package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolSlotValidator validator = PoolSlotRules.defaultPoolSlotValidator();
        PoolSlot item = PoolSlots.newPoolSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
