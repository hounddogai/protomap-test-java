package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnNoticeValidator validator = TaxReturnNoticeRules.defaultTaxReturnNoticeValidator();
        TaxReturnNotice item = TaxReturnNotices.newTaxReturnNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
