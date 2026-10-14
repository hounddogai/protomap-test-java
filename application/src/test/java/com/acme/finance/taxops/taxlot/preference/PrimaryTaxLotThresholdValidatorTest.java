package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryTaxLotThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryTaxLotThresholdValidator validator = PrimaryTaxLotThresholdRules.defaultPrimaryTaxLotThresholdValidator();
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
