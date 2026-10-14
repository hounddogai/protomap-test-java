package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public record CappedNexusWindowPhoneLengthRule(int maxLength) implements CappedNexusWindowRule {
    @Override
    public List<String> check(CappedNexusWindow item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
