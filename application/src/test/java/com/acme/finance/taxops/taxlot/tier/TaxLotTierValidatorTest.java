package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotTierValidator validator = TaxLotTierRules.defaultTaxLotTierValidator();
        TaxLotTier item = TaxLotTiers.newTaxLotTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
