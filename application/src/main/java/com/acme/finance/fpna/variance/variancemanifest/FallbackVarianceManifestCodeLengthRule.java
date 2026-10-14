package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackVarianceManifestCodeLengthRule(int maxLength) implements FallbackVarianceManifestRule {
    @Override
    public List<String> check(FallbackVarianceManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
