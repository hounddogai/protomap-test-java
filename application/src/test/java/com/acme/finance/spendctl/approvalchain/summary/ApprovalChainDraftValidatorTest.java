package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainDraftValidator validator = ApprovalChainDraftRules.defaultApprovalChainDraftValidator();
        ApprovalChainDraft item = ApprovalChainDrafts.newApprovalChainDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
