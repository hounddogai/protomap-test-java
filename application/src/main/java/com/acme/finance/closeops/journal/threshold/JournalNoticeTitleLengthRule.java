package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public record JournalNoticeTitleLengthRule(int maxLength) implements JournalNoticeRule {
    @Override
    public List<String> check(JournalNotice item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
