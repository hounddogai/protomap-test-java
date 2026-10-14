package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualJournalAdjustmentAllowedNameRule(List<String> allowed) implements ManualJournalAdjustmentRule {
    @Override
    public List<String> check(ManualJournalAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is out of range", item.getName())));
        }
        return new ArrayList<>();
    }
}
