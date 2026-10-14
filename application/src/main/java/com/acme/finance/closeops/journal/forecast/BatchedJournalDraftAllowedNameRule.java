package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedJournalDraftAllowedNameRule(List<String> allowed) implements BatchedJournalDraftRule {
    @Override
    public List<String> check(BatchedJournalDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is expired", item.getName())));
        }
        return new ArrayList<>();
    }
}
