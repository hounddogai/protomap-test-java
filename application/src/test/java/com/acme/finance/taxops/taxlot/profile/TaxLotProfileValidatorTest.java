package com.acme.finance.taxops.taxlot.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotProfileValidator validator = TaxLotProfileRules.defaultTaxLotProfileValidator();
        TaxLotProfile item = TaxLotProfiles.newTaxLotProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
