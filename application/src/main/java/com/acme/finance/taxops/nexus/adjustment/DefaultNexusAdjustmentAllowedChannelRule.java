package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultNexusAdjustmentAllowedChannelRule(List<String> allowed) implements DefaultNexusAdjustmentRule {
    @Override
    public List<String> check(DefaultNexusAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is missing", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
