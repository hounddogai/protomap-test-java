package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalJournalScheduleAllowedNameRule(List<String> allowed) implements SeasonalJournalScheduleRule {
    @Override
    public List<String> check(SeasonalJournalSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is duplicated", item.getName())));
        }
        return new ArrayList<>();
    }
}
