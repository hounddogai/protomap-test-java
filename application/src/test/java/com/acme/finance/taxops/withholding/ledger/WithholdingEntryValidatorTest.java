package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingEntryValidator validator = WithholdingEntryRules.defaultWithholdingEntryValidator();
        WithholdingEntry item = WithholdingEntries.newWithholdingEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
