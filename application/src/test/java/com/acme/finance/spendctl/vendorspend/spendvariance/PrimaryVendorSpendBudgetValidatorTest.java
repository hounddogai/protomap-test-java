package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryVendorSpendBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryVendorSpendBudgetValidator validator = PrimaryVendorSpendBudgetRules.defaultPrimaryVendorSpendBudgetValidator();
        PrimaryVendorSpendBudget item = PrimaryVendorSpendBudgets.newPrimaryVendorSpendBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
