package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingLedgerTitleLengthRule(int maxLength) implements ScheduledFilingLedgerRule {
    @Override
    public List<String> check(ScheduledFilingLedger item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
