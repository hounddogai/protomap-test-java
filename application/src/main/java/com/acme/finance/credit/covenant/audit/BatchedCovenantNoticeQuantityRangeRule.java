package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedCovenantNoticeQuantityRangeRule(int min, int max) implements BatchedCovenantNoticeRule {
    @Override
    public List<String> check(BatchedCovenantNotice item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
