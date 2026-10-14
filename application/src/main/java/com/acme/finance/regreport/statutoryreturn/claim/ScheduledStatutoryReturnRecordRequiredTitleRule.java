package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledStatutoryReturnRecordRequiredTitleRule(
        String message) implements ScheduledStatutoryReturnRecordRule {
    @Override
    public List<String> check(ScheduledStatutoryReturnRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
