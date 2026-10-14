package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LegacyApprovalChainSegmentLimitRangeRule(int min, int max) implements LegacyApprovalChainSegmentRule {
    @Override
    public List<String> check(LegacyApprovalChainSegment item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
