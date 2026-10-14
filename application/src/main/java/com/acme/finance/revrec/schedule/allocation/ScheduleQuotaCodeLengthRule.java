package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduleQuotaCodeLengthRule(int maxLength) implements ScheduleQuotaRule {
    @Override
    public List<String> check(ScheduleQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
