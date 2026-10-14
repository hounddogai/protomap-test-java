package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record DefaultJournalBundleRequiredCodeRule(String message) implements DefaultJournalBundleRule {
    @Override
    public List<String> check(DefaultJournalBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
