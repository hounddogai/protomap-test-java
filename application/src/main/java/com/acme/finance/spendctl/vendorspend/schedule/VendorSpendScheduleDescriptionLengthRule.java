package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendScheduleDescriptionLengthRule(int maxLength) implements VendorSpendScheduleRule {
    @Override
    public List<String> check(VendorSpendSchedule item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
