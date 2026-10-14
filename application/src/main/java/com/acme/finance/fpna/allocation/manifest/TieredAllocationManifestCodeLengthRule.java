package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredAllocationManifestCodeLengthRule(int maxLength) implements TieredAllocationManifestRule {
    @Override
    public List<String> check(TieredAllocationManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
