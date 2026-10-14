package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TieredConsolidationRuleRequiredChannelRule(String message) implements TieredConsolidationRuleRule {
    @Override
    public List<String> check(TieredConsolidationRule item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
