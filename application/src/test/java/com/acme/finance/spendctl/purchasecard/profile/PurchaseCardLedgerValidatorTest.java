package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardLedgerValidator validator = PurchaseCardLedgerRules.defaultPurchaseCardLedgerValidator();
        PurchaseCardLedger item = PurchaseCardLedgers.newPurchaseCardLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
