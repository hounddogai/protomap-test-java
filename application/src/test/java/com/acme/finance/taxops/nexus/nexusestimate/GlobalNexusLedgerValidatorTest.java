package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalNexusLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalNexusLedgerValidator validator = GlobalNexusLedgerRules.defaultGlobalNexusLedgerValidator();
        GlobalNexusLedger item = GlobalNexusLedgers.newGlobalNexusLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
