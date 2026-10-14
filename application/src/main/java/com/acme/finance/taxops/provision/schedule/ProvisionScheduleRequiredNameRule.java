package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.List;

public record ProvisionScheduleRequiredNameRule(String message) implements ProvisionScheduleRule {
    @Override
    public List<String> check(ProvisionSchedule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
