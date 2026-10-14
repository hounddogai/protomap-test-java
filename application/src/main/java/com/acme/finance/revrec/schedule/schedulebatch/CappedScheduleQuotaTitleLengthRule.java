package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;

public record CappedScheduleQuotaTitleLengthRule(int maxLength) implements CappedScheduleQuotaRule {
    @Override
    public List<String> check(CappedScheduleQuota item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
