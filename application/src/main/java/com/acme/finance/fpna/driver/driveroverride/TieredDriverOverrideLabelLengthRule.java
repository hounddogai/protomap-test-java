package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverOverrideLabelLengthRule(int maxLength) implements TieredDriverOverrideRule {
    @Override
    public List<String> check(TieredDriverOverride item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
