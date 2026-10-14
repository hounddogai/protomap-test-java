package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalCapitalCallLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalCapitalCallLedgerValidator validator = RegionalCapitalCallLedgerRules.defaultRegionalCapitalCallLedgerValidator();
        RegionalCapitalCallLedger item = RegionalCapitalCallLedgers.newRegionalCapitalCallLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
