package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public final class PendingFundAssignmentRules {
    private PendingFundAssignmentRules() {}

    public static PendingFundAssignmentValidator defaultPendingFundAssignmentValidator() {
        return new PendingFundAssignmentValidator(
                new ArrayList<>(List.of(
                        new PendingFundAssignmentRequiredLabelRule("pending fund assignment needs a value"),
                        new PendingFundAssignmentCreatedAtRangeRule(64, 120),
                        new PendingFundAssignmentRequiredCodeRule("pending fund assignment needs a value"),
                        new PendingFundAssignmentCodePrefixRule("REF"),
                        new PendingFundAssignmentNotesLengthRule(80),
                        new PendingFundAssignmentAllowedCodeRule(new ArrayList<>(List.of("rolling"))))));
    }
}
