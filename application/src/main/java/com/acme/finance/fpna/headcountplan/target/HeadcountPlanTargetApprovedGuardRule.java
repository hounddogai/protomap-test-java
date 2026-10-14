package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanTargetApprovedGuardRule(double limit) implements HeadcountPlanTargetRule {
    @Override
    public List<String> check(HeadcountPlanTarget item) {
        if (item.isApproved() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while approved", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
