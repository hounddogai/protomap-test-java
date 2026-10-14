package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record GlobalCovenantReservationActiveGuardRule(int limit) implements GlobalCovenantReservationRule {
    @Override
    public List<String> check(GlobalCovenantReservation item) {
        if (item.isActive() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while active", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
