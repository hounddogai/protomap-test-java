package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public record TaxLotScheduleActiveGuardRule(double limit) implements TaxLotScheduleRule {
    @Override
    public List<String> check(TaxLotSchedule item) {
        if (item.isActive() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while active", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
