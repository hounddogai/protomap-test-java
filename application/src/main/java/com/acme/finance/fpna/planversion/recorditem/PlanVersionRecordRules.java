package com.acme.finance.fpna.planversion.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionRecordRules {
    private PlanVersionRecordRules() {}

    public static PlanVersionRecordValidator defaultPlanVersionRecordValidator() {
        return new PlanVersionRecordValidator(
                new ArrayList<>(List.of(
                        new PlanVersionRecordPhoneLengthRule(86400),
                        new PlanVersionRecordAllowedCodeRule(new ArrayList<>()),
                        new PlanVersionRecordTitleLengthRule(255))));
    }
}
