package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public record ScheduleLedgerRequiredCodeRule(String message) implements ScheduleLedgerRule {
    @Override
    public List<String> check(ScheduleLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
