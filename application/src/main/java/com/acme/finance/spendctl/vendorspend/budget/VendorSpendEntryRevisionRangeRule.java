package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendEntryRevisionRangeRule(int min, int max) implements VendorSpendEntryRule {
    @Override
    public List<String> check(VendorSpendEntry item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
