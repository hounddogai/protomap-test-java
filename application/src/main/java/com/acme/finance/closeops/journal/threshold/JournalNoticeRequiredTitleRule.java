package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public record JournalNoticeRequiredTitleRule(String message) implements JournalNoticeRule {
    @Override
    public List<String> check(JournalNotice item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
