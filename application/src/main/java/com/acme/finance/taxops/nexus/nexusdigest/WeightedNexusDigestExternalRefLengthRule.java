package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public record WeightedNexusDigestExternalRefLengthRule(int maxLength) implements WeightedNexusDigestRule {
    @Override
    public List<String> check(WeightedNexusDigest item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
