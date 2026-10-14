package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitRecordRequiredTitleRule(String message) implements SpendLimitRecordRule {
    @Override
    public List<String> check(SpendLimitRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
