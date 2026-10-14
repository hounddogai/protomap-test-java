package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendRecordTaxRateRangeRule(double min, double max) implements VendorSpendRecordRule {
    @Override
    public List<String> check(VendorSpendRecord item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
