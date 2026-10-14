package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public record CappedWithholdingBundleRequiredSourceRule(String message) implements CappedWithholdingBundleRule {
    @Override
    public List<String> check(CappedWithholdingBundle item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
