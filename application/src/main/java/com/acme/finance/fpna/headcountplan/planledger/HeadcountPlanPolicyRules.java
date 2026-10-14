package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanPolicyRules {
    private HeadcountPlanPolicyRules() {}

    public static HeadcountPlanPolicyValidator defaultHeadcountPlanPolicyValidator() {
        return new HeadcountPlanPolicyValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanPolicyFloorValueRangeRule(5.7, 3270.1),
                        new HeadcountPlanPolicyWeightRangeRule(4.9, 2691.6),
                        new HeadcountPlanPolicyExposureRangeRule(7.7, 2685.6),
                        new HeadcountPlanPolicyCodeLengthRule(1000),
                        new HeadcountPlanPolicyChecksumLengthRule(255),
                        new HeadcountPlanPolicyRequiredCodeRule("headcount plan policy needs a value"))));
    }
}
