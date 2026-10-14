package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record RollingRightOfUseRecordCeilingRangeRule(double min, double max) implements RollingRightOfUseRecordRule {
    @Override
    public List<String> check(RollingRightOfUseRecord item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
