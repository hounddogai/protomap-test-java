package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveFilingScheduleOwnerIdLengthRule(int maxLength) implements AdaptiveFilingScheduleRule {
    @Override
    public List<String> check(AdaptiveFilingSchedule item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
