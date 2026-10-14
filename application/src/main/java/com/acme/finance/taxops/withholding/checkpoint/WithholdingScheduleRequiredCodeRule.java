package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WithholdingScheduleRequiredCodeRule(String message) implements WithholdingScheduleRule {
    @Override
    public List<String> check(WithholdingSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
