package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FundSummaryAllowedChannelRule(List<String> allowed) implements FundSummaryRule {
    @Override
    public List<String> check(FundSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is blocked", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
