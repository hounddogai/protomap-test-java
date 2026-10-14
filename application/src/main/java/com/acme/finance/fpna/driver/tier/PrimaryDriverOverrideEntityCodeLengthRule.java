package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDriverOverrideEntityCodeLengthRule(int maxLength) implements PrimaryDriverOverrideRule {
    @Override
    public List<String> check(PrimaryDriverOverride item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
