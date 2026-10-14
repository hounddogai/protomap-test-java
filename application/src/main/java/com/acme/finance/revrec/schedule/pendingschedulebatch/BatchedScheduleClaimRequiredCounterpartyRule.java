package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record BatchedScheduleClaimRequiredCounterpartyRule(String message) implements BatchedScheduleClaimRule {
    @Override
    public List<String> check(BatchedScheduleClaim item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
