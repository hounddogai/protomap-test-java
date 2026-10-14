package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public final class CappedApprovalChainCheckpointRules {
    private CappedApprovalChainCheckpointRules() {}

    public static CappedApprovalChainCheckpointValidator defaultCappedApprovalChainCheckpointValidator() {
        return new CappedApprovalChainCheckpointValidator(
                new ArrayList<>(List.of(
                        new CappedApprovalChainCheckpointBookingDateRangeRule(3600, 3600),
                        new CappedApprovalChainCheckpointCodeLengthRule(32),
                        new CappedApprovalChainCheckpointAttemptsRangeRule(16, 64),
                        new CappedApprovalChainCheckpointBatchSizeRangeRule(32, 255),
                        new CappedApprovalChainCheckpointTaxRateRangeRule(0.5, 1328.4),
                        new CappedApprovalChainCheckpointCodePrefixRule("OPS"))));
    }
}
