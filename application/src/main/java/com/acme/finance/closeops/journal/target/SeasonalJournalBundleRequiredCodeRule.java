package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalJournalBundleRequiredCodeRule(String message) implements SeasonalJournalBundleRule {
    @Override
    public List<String> check(SeasonalJournalBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
