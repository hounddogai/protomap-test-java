package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public record NexusAdjustmentChannelLengthRule(int maxLength) implements NexusAdjustmentRule {
    @Override
    public List<String> check(NexusAdjustment item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
