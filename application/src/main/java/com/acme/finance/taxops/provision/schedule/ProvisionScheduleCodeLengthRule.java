package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.List;

public record ProvisionScheduleCodeLengthRule(int maxLength) implements ProvisionScheduleRule {
    @Override
    public List<String> check(ProvisionSchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
