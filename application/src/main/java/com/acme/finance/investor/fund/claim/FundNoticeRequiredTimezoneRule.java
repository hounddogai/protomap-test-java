package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundNoticeRequiredTimezoneRule(String message) implements FundNoticeRule {
    @Override
    public List<String> check(FundNotice item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
