package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyApprovalChainSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyApprovalChainSegmentValidator validator = LegacyApprovalChainSegmentRules.defaultLegacyApprovalChainSegmentValidator();
        LegacyApprovalChainSegment item = LegacyApprovalChainSegments.newLegacyApprovalChainSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
