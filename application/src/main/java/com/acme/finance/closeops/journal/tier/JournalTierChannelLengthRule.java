package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public record JournalTierChannelLengthRule(int maxLength) implements JournalTierRule {
    @Override
    public List<String> check(JournalTier item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
