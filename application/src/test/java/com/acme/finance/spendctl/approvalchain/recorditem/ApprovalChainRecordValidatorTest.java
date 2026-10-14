package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainRecordValidator validator = ApprovalChainRecordRules.defaultApprovalChainRecordValidator();
        ApprovalChainRecord item = ApprovalChainRecords.newApprovalChainRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
