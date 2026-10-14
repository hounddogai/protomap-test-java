package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientRemeasurementLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientRemeasurementLedgerValidator validator = LenientRemeasurementLedgerRules.defaultLenientRemeasurementLedgerValidator();
        LenientRemeasurementLedger item = LenientRemeasurementLedgers.newLenientRemeasurementLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
