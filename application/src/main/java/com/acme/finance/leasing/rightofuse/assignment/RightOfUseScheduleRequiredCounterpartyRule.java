package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseScheduleRequiredCounterpartyRule(String message) implements RightOfUseScheduleRule {
    @Override
    public List<String> check(RightOfUseSchedule item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
