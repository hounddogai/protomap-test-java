package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseAssignmentPriorityRangeRule(int min, int max) implements ManualRightOfUseAssignmentRule {
    @Override
    public List<String> check(ManualRightOfUseAssignment item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
