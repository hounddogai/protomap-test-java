package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxLotScheduleCodePrefixRule(String prefix) implements TaxLotScheduleRule {
    @Override
    public List<String> check(TaxLotSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
