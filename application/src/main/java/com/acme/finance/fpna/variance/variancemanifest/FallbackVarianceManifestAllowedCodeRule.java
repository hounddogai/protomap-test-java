package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackVarianceManifestAllowedCodeRule(List<String> allowed) implements FallbackVarianceManifestRule {
    @Override
    public List<String> check(FallbackVarianceManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
