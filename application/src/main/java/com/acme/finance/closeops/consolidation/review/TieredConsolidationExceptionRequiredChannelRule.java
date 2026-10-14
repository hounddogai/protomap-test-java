package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record TieredConsolidationExceptionRequiredChannelRule(
        String message) implements TieredConsolidationExceptionRule {
    @Override
    public List<String> check(TieredConsolidationException item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
