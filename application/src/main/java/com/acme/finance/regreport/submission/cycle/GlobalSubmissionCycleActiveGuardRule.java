package com.acme.finance.regreport.submission.cycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalSubmissionCycleActiveGuardRule(double limit) implements GlobalSubmissionCycleRule {
    @Override
    public List<String> check(GlobalSubmissionCycle item) {
        if (item.isActive() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while active", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
