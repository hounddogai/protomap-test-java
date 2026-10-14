package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseRollupExposureRangeRule(double min, double max) implements ManualRightOfUseRollupRule {
    @Override
    public List<String> check(ManualRightOfUseRollup item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
