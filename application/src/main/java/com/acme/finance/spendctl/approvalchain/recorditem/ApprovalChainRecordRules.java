package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainRecordRules {
    private ApprovalChainRecordRules() {}

    public static ApprovalChainRecordValidator defaultApprovalChainRecordValidator() {
        return new ApprovalChainRecordValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainRecordBookingDateRangeRule(64, 1000),
                        new ApprovalChainRecordCostCenterLengthRule(16),
                        new ApprovalChainRecordCodeLengthRule(86400),
                        new ApprovalChainRecordApprovalLimitRangeRule(2.9, 4758.9))));
    }
}
