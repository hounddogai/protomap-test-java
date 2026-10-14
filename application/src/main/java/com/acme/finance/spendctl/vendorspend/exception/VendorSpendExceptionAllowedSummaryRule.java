package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VendorSpendExceptionAllowedSummaryRule(List<String> allowed) implements VendorSpendExceptionRule {
    @Override
    public List<String> check(VendorSpendException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is missing", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
