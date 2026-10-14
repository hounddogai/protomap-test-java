package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;
import java.util.List;

public record StrictScheduleSlotChecksumLengthRule(int maxLength) implements StrictScheduleSlotRule {
    @Override
    public List<String> check(StrictScheduleSlot item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
