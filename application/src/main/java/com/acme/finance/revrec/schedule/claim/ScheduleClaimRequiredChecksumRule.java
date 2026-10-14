package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduleClaimRequiredChecksumRule(String message) implements ScheduleClaimRule {
    @Override
    public List<String> check(ScheduleClaim item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
