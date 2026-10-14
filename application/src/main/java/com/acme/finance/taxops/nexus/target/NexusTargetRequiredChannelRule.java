package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public record NexusTargetRequiredChannelRule(String message) implements NexusTargetRule {
    @Override
    public List<String> check(NexusTarget item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
