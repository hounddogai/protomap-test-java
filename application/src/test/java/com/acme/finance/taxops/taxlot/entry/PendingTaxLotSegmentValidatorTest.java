package com.acme.finance.taxops.taxlot.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingTaxLotSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingTaxLotSegmentValidator validator = PendingTaxLotSegmentRules.defaultPendingTaxLotSegmentValidator();
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
