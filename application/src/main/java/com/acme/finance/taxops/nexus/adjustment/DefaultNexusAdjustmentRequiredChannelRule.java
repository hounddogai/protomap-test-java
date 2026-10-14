package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DefaultNexusAdjustmentRequiredChannelRule(String message) implements DefaultNexusAdjustmentRule {
    @Override
    public List<String> check(DefaultNexusAdjustment item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
