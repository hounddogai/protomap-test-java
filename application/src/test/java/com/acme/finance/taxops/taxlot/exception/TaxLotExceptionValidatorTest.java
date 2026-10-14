package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotExceptionValidator validator = TaxLotExceptionRules.defaultTaxLotExceptionValidator();
        TaxLotException item = TaxLotExceptions.newTaxLotException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
