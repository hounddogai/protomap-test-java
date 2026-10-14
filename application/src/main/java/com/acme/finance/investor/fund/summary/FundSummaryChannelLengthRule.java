package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public record FundSummaryChannelLengthRule(int maxLength) implements FundSummaryRule {
    @Override
    public List<String> check(FundSummary item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
