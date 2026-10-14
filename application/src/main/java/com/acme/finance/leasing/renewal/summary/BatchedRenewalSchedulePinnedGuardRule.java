package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public record BatchedRenewalSchedulePinnedGuardRule(int limit) implements BatchedRenewalScheduleRule {
    @Override
    public List<String> check(BatchedRenewalSchedule item) {
        if (item.isPinned() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while pinned", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
