package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public record FilingBundleRequiredSourceRule(String message) implements FilingBundleRule {
    @Override
    public List<String> check(FilingBundle item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
