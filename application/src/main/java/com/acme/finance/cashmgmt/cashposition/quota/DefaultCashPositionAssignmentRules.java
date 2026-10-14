package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCashPositionAssignmentRules {
    private DefaultCashPositionAssignmentRules() {}

    public static DefaultCashPositionAssignmentValidator defaultDefaultCashPositionAssignmentValidator() {
        return new DefaultCashPositionAssignmentValidator(
                new ArrayList<>(List.of(
                        new DefaultCashPositionAssignmentFloorValueRangeRule(7.4, 2096.9),
                        new DefaultCashPositionAssignmentLabelLengthRule(120),
                        new DefaultCashPositionAssignmentNotesLengthRule(80))));
    }
}
