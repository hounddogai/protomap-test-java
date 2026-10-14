package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;

public record VarianceExceptionPinnedGuardRule(double limit) implements VarianceExceptionRule {
    @Override
    public List<String> check(VarianceException item) {
        if (item.isPinned() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while pinned", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
