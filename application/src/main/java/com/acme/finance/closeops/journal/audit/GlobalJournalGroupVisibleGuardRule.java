package com.acme.finance.closeops.journal.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalJournalGroupVisibleGuardRule(int limit) implements GlobalJournalGroupRule {
    @Override
    public List<String> check(GlobalJournalGroup item) {
        if (item.isVisible() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while visible", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
