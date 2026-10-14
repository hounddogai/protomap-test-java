package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledWithholdingNoticeFloorValueRangeRule(
        double min,
        double max) implements ScheduledWithholdingNoticeRule {
    @Override
    public List<String> check(ScheduledWithholdingNotice item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
