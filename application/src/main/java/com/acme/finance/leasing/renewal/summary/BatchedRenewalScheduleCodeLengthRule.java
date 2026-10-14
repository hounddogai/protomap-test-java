package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public record BatchedRenewalScheduleCodeLengthRule(int maxLength) implements BatchedRenewalScheduleRule {
    @Override
    public List<String> check(BatchedRenewalSchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
