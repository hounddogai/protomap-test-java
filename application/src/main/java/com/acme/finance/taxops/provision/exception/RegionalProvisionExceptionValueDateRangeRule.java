package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;

public record RegionalProvisionExceptionValueDateRangeRule(int min, int max) implements RegionalProvisionExceptionRule {
    @Override
    public List<String> check(RegionalProvisionException item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
