package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;

public record CappedScheduleQuotaRequiredTitleRule(String message) implements CappedScheduleQuotaRule {
    @Override
    public List<String> check(CappedScheduleQuota item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
