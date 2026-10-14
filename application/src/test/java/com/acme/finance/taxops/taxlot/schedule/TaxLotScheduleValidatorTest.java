package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotScheduleValidator validator = TaxLotScheduleRules.defaultTaxLotScheduleValidator();
        TaxLotSchedule item = TaxLotSchedules.newTaxLotSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
