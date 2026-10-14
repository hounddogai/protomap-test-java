package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public record WeightedNexusDigestNameLengthRule(int maxLength) implements WeightedNexusDigestRule {
    @Override
    public List<String> check(WeightedNexusDigest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
