package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualVendorSpendScheduleCodePrefixRule(String prefix) implements ManualVendorSpendScheduleRule {
    @Override
    public List<String> check(ManualVendorSpendSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
