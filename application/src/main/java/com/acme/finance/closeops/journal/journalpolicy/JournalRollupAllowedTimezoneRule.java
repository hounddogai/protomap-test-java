package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record JournalRollupAllowedTimezoneRule(List<String> allowed) implements JournalRollupRule {
    @Override
    public List<String> check(JournalRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is out of range", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
