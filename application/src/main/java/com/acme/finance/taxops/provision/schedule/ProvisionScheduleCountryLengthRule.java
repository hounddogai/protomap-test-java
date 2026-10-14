package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.List;

public record ProvisionScheduleCountryLengthRule(int maxLength) implements ProvisionScheduleRule {
    @Override
    public List<String> check(ProvisionSchedule item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
