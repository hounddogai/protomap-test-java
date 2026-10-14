package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalRenewalReservationPinnedGuardRule(double limit) implements GlobalRenewalReservationRule {
    @Override
    public List<String> check(GlobalRenewalReservation item) {
        if (item.isPinned() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while pinned", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
