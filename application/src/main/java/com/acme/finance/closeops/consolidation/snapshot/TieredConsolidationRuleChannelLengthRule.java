package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TieredConsolidationRuleChannelLengthRule(int maxLength) implements TieredConsolidationRuleRule {
    @Override
    public List<String> check(TieredConsolidationRule item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
