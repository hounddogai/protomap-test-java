package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryScheduleBatchRules {
    private PrimaryScheduleBatchRules() {}

    public static PrimaryScheduleBatchValidator defaultPrimaryScheduleBatchValidator() {
        return new PrimaryScheduleBatchValidator(
                new ArrayList<>(List.of(
                        new PrimaryScheduleBatchApprovalLimitRangeRule(9.4, 2827.3),
                        new PrimaryScheduleBatchNotesLengthRule(64),
                        new PrimaryScheduleBatchTitleLengthRule(16),
                        new PrimaryScheduleBatchCodePrefixRule("OPS"))));
    }
}
