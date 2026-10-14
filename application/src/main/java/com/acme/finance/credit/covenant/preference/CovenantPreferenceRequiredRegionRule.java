package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public record CovenantPreferenceRequiredRegionRule(String message) implements CovenantPreferenceRule {
    @Override
    public List<String> check(CovenantPreference item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
