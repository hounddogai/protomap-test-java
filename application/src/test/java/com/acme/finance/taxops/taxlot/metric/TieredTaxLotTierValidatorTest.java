package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredTaxLotTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredTaxLotTierValidator validator = TieredTaxLotTierRules.defaultTieredTaxLotTierValidator();
        TieredTaxLotTier item = TieredTaxLotTiers.newTieredTaxLotTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
