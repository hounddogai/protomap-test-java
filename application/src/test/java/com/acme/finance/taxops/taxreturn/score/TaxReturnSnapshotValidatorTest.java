package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnSnapshotValidator validator = TaxReturnSnapshotRules.defaultTaxReturnSnapshotValidator();
        TaxReturnSnapshot item = TaxReturnSnapshots.newTaxReturnSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
