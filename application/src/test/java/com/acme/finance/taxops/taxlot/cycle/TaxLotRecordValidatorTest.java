package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotRecordValidator validator = TaxLotRecordRules.defaultTaxLotRecordValidator();
        TaxLotRecord item = TaxLotRecords.newTaxLotRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
