package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalRightOfUseMilestoneNotesLengthRule(int maxLength) implements GlobalRightOfUseMilestoneRule {
    @Override
    public List<String> check(GlobalRightOfUseMilestone item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
