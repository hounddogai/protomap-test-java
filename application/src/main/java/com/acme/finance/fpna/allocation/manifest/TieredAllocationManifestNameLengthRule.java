package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredAllocationManifestNameLengthRule(int maxLength) implements TieredAllocationManifestRule {
    @Override
    public List<String> check(TieredAllocationManifest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
