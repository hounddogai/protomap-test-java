package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;

public record ManualVendorSpendScheduleCountryLengthRule(int maxLength) implements ManualVendorSpendScheduleRule {
    @Override
    public List<String> check(ManualVendorSpendSchedule item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
