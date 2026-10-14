package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalMappingVisibleGuardRule(int limit) implements AdaptiveJournalMappingRule {
    @Override
    public List<String> check(AdaptiveJournalMapping item) {
        if (item.isVisible() && item.getValueDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("value date %s exceeds %s while visible", item.getValueDate(), limit)));
        }
        return new ArrayList<>();
    }
}
