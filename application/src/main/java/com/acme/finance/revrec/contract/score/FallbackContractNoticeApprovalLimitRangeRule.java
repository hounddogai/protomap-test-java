package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record FallbackContractNoticeApprovalLimitRangeRule(
        double min,
        double max) implements FallbackContractNoticeRule {
    @Override
    public List<String> check(FallbackContractNotice item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
