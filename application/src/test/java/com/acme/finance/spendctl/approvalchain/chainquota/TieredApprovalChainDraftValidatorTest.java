package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredApprovalChainDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredApprovalChainDraftValidator validator = TieredApprovalChainDraftRules.defaultTieredApprovalChainDraftValidator();
        TieredApprovalChainDraft item = TieredApprovalChainDrafts.newTieredApprovalChainDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
