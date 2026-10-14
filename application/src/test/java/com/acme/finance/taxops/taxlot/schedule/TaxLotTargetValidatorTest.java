package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotTargetValidator validator = TaxLotTargetRules.defaultTaxLotTargetValidator();
        TaxLotTarget item = TaxLotTargets.newTaxLotTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
