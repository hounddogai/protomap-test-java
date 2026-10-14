package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public record DeferralScheduleRequiredNameRule(String message) implements DeferralScheduleRule {
    @Override
    public List<String> check(DeferralSchedule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
