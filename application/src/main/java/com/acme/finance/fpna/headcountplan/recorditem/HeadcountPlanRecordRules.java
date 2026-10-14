package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanRecordRules {
    private HeadcountPlanRecordRules() {}

    public static HeadcountPlanRecordValidator defaultHeadcountPlanRecordValidator() {
        return new HeadcountPlanRecordValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanRecordLabelLengthRule(32),
                        new HeadcountPlanRecordBudgetRangeRule(1.2, 1906.9),
                        new HeadcountPlanRecordRequiredCodeRule("headcount plan record needs this field"),
                        new HeadcountPlanRecordPhoneLengthRule(1000),
                        new HeadcountPlanRecordCodePrefixRule("REF"))));
    }
}
