package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public record ManualVarianceManifestRegionLengthRule(int maxLength) implements ManualVarianceManifestRule {
    @Override
    public List<String> check(ManualVarianceManifest item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
