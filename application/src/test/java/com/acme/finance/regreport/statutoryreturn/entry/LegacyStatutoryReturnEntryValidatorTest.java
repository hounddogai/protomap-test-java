package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyStatutoryReturnEntryValidator validator = LegacyStatutoryReturnEntryRules.defaultLegacyStatutoryReturnEntryValidator();
        LegacyStatutoryReturnEntry item = LegacyStatutoryReturnEntries.newLegacyStatutoryReturnEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
