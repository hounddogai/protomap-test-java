package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementScheduleAllowedTitleRule(List<String> allowed) implements RemeasurementScheduleRule {
    @Override
    public List<String> check(RemeasurementSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is missing", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
