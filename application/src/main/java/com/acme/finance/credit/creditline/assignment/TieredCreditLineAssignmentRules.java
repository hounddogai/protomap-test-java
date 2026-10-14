package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public final class TieredCreditLineAssignmentRules {
    private TieredCreditLineAssignmentRules() {}

    public static TieredCreditLineAssignmentValidator defaultTieredCreditLineAssignmentValidator() {
        return new TieredCreditLineAssignmentValidator(
                new ArrayList<>(List.of(
                        new TieredCreditLineAssignmentCodePrefixRule("Q"),
                        new TieredCreditLineAssignmentContactEmailLengthRule(16),
                        new TieredCreditLineAssignmentCodeLengthRule(120),
                        new TieredCreditLineAssignmentRequiredCodeRule("tiered credit line assignment needs this field"))));
    }
}
