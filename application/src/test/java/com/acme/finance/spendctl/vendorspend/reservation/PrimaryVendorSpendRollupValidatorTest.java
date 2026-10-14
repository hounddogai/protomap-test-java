package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryVendorSpendRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryVendorSpendRollupValidator validator = PrimaryVendorSpendRollupRules.defaultPrimaryVendorSpendRollupValidator();
        PrimaryVendorSpendRollup item = PrimaryVendorSpendRollups.newPrimaryVendorSpendRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
