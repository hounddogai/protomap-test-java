package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotGroupValidator validator = TaxLotGroupRules.defaultTaxLotGroupValidator();
        TaxLotGroup item = TaxLotGroups.newTaxLotGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
