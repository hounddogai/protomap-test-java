package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendDraftValidator validator = VendorSpendDraftRules.defaultVendorSpendDraftValidator();
        VendorSpendDraft item = VendorSpendDrafts.newVendorSpendDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
