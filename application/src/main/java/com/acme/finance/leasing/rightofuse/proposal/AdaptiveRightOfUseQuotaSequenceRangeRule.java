package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRightOfUseQuotaSequenceRangeRule(int min, int max) implements AdaptiveRightOfUseQuotaRule {
    @Override
    public List<String> check(AdaptiveRightOfUseQuota item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
