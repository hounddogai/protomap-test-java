package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseAssignmentBookingDateRangeRule(
        int min,
        int max) implements ManualRightOfUseAssignmentRule {
    @Override
    public List<String> check(ManualRightOfUseAssignment item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
