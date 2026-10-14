package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record CappedFundTargetRequiredChannelRule(String message) implements CappedFundTargetRule {
    @Override
    public List<String> check(CappedFundTarget item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
