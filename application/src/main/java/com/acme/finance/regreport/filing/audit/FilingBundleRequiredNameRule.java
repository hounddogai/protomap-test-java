package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record FilingBundleRequiredNameRule(String message) implements FilingBundleRule {
    @Override
    public List<String> check(FilingBundle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
