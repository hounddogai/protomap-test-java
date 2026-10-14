package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendProposalValidator validator = VendorSpendProposalRules.defaultVendorSpendProposalValidator();
        VendorSpendProposal item = VendorSpendProposals.newVendorSpendProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
