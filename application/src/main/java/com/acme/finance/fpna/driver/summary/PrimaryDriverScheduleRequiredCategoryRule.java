package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDriverScheduleRequiredCategoryRule(String message) implements PrimaryDriverScheduleRule {
    @Override
    public List<String> check(PrimaryDriverSchedule item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
