package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WithholdingScheduleRequiredLabelRule(String message) implements WithholdingScheduleRule {
    @Override
    public List<String> check(WithholdingSchedule item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
