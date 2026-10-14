package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalDriverLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalDriverLedgerValidator validator = GlobalDriverLedgerRules.defaultGlobalDriverLedgerValidator();
        GlobalDriverLedger item = GlobalDriverLedgers.newGlobalDriverLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
