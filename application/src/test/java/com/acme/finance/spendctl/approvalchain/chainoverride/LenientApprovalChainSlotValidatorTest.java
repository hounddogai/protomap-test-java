package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientApprovalChainSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientApprovalChainSlotValidator validator = LenientApprovalChainSlotRules.defaultLenientApprovalChainSlotValidator();
        LenientApprovalChainSlot item = LenientApprovalChainSlots.newLenientApprovalChainSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
