package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingNoticeRequiredCodeRule(String message) implements ScheduledFilingNoticeRule {
    @Override
    public List<String> check(ScheduledFilingNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
