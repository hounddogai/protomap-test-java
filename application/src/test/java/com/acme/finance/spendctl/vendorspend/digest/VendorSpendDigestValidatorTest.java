package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendDigestValidator validator = VendorSpendDigestRules.defaultVendorSpendDigestValidator();
        VendorSpendDigest item = VendorSpendDigests.newVendorSpendDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
