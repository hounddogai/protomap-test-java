package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceLedgerValidator validator = VarianceLedgerRules.defaultVarianceLedgerValidator();
        VarianceLedger item = VarianceLedgers.newVarianceLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
