package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalRightOfUseMilestoneRequiredNotesRule(String message) implements GlobalRightOfUseMilestoneRule {
    @Override
    public List<String> check(GlobalRightOfUseMilestone item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
