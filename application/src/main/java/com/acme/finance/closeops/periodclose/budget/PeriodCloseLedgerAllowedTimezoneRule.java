package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PeriodCloseLedgerAllowedTimezoneRule(List<String> allowed) implements PeriodCloseLedgerRule {
    @Override
    public List<String> check(PeriodCloseLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is missing", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
