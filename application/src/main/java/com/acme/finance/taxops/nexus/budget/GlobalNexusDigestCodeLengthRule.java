package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusDigestCodeLengthRule(int maxLength) implements GlobalNexusDigestRule {
    @Override
    public List<String> check(GlobalNexusDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
