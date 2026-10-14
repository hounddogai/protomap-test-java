package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitRequestRequiredChannelRule(String message) implements GlobalSpendLimitRequestRule {
    @Override
    public List<String> check(GlobalSpendLimitRequest item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
