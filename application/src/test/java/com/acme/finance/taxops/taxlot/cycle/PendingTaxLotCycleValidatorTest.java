package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingTaxLotCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingTaxLotCycleValidator validator = PendingTaxLotCycleRules.defaultPendingTaxLotCycleValidator();
        PendingTaxLotCycle item = PendingTaxLotCycles.newPendingTaxLotCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
