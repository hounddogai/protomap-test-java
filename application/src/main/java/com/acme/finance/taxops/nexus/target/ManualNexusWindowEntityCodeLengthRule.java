package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public record ManualNexusWindowEntityCodeLengthRule(int maxLength) implements ManualNexusWindowRule {
    @Override
    public List<String> check(ManualNexusWindow item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
