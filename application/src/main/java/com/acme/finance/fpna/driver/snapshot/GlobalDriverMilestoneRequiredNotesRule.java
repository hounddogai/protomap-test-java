package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverMilestoneRequiredNotesRule(String message) implements GlobalDriverMilestoneRule {
    @Override
    public List<String> check(GlobalDriverMilestone item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
