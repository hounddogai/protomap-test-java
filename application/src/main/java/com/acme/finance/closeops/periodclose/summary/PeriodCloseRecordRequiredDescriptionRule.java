package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseRecordRequiredDescriptionRule(String message) implements PeriodCloseRecordRule {
    @Override
    public List<String> check(PeriodCloseRecord item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
