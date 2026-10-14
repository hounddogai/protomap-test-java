package com.acme.finance.revrec.schedule.variance;

import java.util.ArrayList;
import java.util.List;

public record ScheduleSlotExternalRefLengthRule(int maxLength) implements ScheduleSlotRule {
    @Override
    public List<String> check(ScheduleSlot item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
