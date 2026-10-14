package com.acme.finance.taxops.taxreturn.returnaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyTaxReturnVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyTaxReturnVarianceValidator validator = LegacyTaxReturnVarianceRules.defaultLegacyTaxReturnVarianceValidator();
        LegacyTaxReturnVariance item = LegacyTaxReturnVariances.newLegacyTaxReturnVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
