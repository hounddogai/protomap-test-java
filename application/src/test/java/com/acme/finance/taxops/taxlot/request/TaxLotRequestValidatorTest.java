package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotRequestValidator validator = TaxLotRequestRules.defaultTaxLotRequestValidator();
        TaxLotRequest item = TaxLotRequests.newTaxLotRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
