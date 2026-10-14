package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public record TaxLotScheduleLocaleLengthRule(int maxLength) implements TaxLotScheduleRule {
    @Override
    public List<String> check(TaxLotSchedule item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
