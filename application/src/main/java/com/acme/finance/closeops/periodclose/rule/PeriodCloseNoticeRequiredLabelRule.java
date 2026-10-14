package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseNoticeRequiredLabelRule(String message) implements PeriodCloseNoticeRule {
    @Override
    public List<String> check(PeriodCloseNotice item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
