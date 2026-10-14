package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseScheduleRules {
    private RightOfUseScheduleRules() {}

    public static RightOfUseScheduleValidator defaultRightOfUseScheduleValidator() {
        return new RightOfUseScheduleValidator(
                new ArrayList<>(List.of(
                        new RightOfUseScheduleQuantityRangeRule(80, 255),
                        new RightOfUseScheduleCodePrefixRule("X"),
                        new RightOfUseScheduleCostRangeRule(0.5, 1349.0),
                        new RightOfUseScheduleRequiredCounterpartyRule("right of use schedule needs a value"),
                        new RightOfUseScheduleRequiredNameRule("right of use schedule needs a value"),
                        new RightOfUseScheduleLedgerCodeLengthRule(64))));
    }
}
