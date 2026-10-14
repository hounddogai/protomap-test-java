package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record RollingNexusRequestTitleLengthRule(int maxLength) implements RollingNexusRequestRule {
    @Override
    public List<String> check(RollingNexusRequest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
