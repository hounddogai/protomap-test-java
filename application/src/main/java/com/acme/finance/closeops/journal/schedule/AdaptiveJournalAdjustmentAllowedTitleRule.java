package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalAdjustmentAllowedTitleRule(List<String> allowed) implements AdaptiveJournalAdjustmentRule {
    @Override
    public List<String> check(AdaptiveJournalAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
