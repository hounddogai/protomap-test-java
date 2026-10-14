package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalVendorSpendScheduleNameLengthRule(int maxLength) implements SeasonalVendorSpendScheduleRule {
    @Override
    public List<String> check(SeasonalVendorSpendSchedule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
