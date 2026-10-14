package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public record WeightedNexusDigestRequiredCodeRule(String message) implements WeightedNexusDigestRule {
    @Override
    public List<String> check(WeightedNexusDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
