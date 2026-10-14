package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public record FilingExceptionRequiredRegionRule(String message) implements FilingExceptionRule {
    @Override
    public List<String> check(FilingException item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
