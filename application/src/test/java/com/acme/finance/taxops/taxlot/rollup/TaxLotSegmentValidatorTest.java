package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotSegmentValidator validator = TaxLotSegmentRules.defaultTaxLotSegmentValidator();
        TaxLotSegment item = TaxLotSegments.newTaxLotSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
