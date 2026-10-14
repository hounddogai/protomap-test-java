package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;

public final class LenientSweepAssignmentRules {
    private LenientSweepAssignmentRules() {}

    public static LenientSweepAssignmentValidator defaultLenientSweepAssignmentValidator() {
        return new LenientSweepAssignmentValidator(
                new ArrayList<>(List.of(
                        new LenientSweepAssignmentTitleLengthRule(3600),
                        new LenientSweepAssignmentRequiredCodeRule("lenient sweep assignment needs a value"),
                        new LenientSweepAssignmentCodeLengthRule(120),
                        new LenientSweepAssignmentMarginRangeRule(6.5, 3367.4),
                        new LenientSweepAssignmentCodePrefixRule("X"))));
    }
}
