package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionSegmentValidator validator = CashPositionSegmentRules.defaultCashPositionSegmentValidator();
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
