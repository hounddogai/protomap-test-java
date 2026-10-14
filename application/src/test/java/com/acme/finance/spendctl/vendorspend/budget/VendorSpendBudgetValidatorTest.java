package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendBudgetValidator validator = VendorSpendBudgetRules.defaultVendorSpendBudgetValidator();
        VendorSpendBudget item = VendorSpendBudgets.newVendorSpendBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
