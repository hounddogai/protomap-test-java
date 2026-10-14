package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanBatchRules {
    private HeadcountPlanBatchRules() {}

    public static HeadcountPlanBatchValidator defaultHeadcountPlanBatchValidator() {
        return new HeadcountPlanBatchValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanBatchRequiredLabelRule("headcount plan batch needs this field"),
                        new HeadcountPlanBatchRequiredNotesRule("headcount plan batch needs this field"),
                        new HeadcountPlanBatchCodeLengthRule(3600),
                        new HeadcountPlanBatchAllowedNotesRule(new ArrayList<>()))));
    }
}
