package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;

public record CappedProvisionWindowValueDateRangeRule(int min, int max) implements CappedProvisionWindowRule {
    @Override
    public List<String> check(CappedProvisionWindow item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
