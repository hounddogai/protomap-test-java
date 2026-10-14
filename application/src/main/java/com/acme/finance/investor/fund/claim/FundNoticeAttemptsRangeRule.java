package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundNoticeAttemptsRangeRule(int min, int max) implements FundNoticeRule {
    @Override
    public List<String> check(FundNotice item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
