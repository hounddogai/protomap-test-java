package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanSegmentRules {
    private HeadcountPlanSegmentRules() {}

    public static HeadcountPlanSegmentValidator defaultHeadcountPlanSegmentValidator() {
        return new HeadcountPlanSegmentValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanSegmentRequiredEntityCodeRule("headcount plan segment needs a value"),
                        new HeadcountPlanSegmentRequiredOwnerIdRule("headcount plan segment needs a value"),
                        new HeadcountPlanSegmentCodePrefixRule("Q"))));
    }
}
