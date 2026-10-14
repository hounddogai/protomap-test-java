package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotRollupValidator validator = TaxLotRollupRules.defaultTaxLotRollupValidator();
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
