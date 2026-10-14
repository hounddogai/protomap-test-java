package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record RollingNexusRequestCodeLengthRule(int maxLength) implements RollingNexusRequestRule {
    @Override
    public List<String> check(RollingNexusRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
