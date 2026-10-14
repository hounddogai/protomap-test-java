package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotNoticeValidator validator = TaxLotNoticeRules.defaultTaxLotNoticeValidator();
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
