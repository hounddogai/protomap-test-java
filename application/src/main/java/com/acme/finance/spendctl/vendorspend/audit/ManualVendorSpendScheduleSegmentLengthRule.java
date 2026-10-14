package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;

public record ManualVendorSpendScheduleSegmentLengthRule(int maxLength) implements ManualVendorSpendScheduleRule {
    @Override
    public List<String> check(ManualVendorSpendSchedule item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
