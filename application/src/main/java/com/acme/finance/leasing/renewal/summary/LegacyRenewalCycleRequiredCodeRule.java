package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public record LegacyRenewalCycleRequiredCodeRule(String message) implements LegacyRenewalCycleRule {
    @Override
    public List<String> check(LegacyRenewalCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
