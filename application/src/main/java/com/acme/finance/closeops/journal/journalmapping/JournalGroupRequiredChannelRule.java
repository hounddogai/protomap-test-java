package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public record JournalGroupRequiredChannelRule(String message) implements JournalGroupRule {
    @Override
    public List<String> check(JournalGroup item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
