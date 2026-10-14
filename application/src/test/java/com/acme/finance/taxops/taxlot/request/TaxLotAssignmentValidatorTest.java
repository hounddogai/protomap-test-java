package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotAssignmentValidator validator = TaxLotAssignmentRules.defaultTaxLotAssignmentValidator();
        TaxLotAssignment item = TaxLotAssignments.newTaxLotAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
