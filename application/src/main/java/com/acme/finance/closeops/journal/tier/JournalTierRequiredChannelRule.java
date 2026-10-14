package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public record JournalTierRequiredChannelRule(String message) implements JournalTierRule {
    @Override
    public List<String> check(JournalTier item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
