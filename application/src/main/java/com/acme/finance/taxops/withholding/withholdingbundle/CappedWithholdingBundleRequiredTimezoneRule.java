package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public record CappedWithholdingBundleRequiredTimezoneRule(String message) implements CappedWithholdingBundleRule {
    @Override
    public List<String> check(CappedWithholdingBundle item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
