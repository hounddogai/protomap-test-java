package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record RollingRightOfUseRecordCreatedAtRangeRule(int min, int max) implements RollingRightOfUseRecordRule {
    @Override
    public List<String> check(RollingRightOfUseRecord item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
