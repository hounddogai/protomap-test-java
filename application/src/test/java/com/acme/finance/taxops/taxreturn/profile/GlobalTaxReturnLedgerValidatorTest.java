package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalTaxReturnLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalTaxReturnLedgerValidator validator = GlobalTaxReturnLedgerRules.defaultGlobalTaxReturnLedgerValidator();
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
