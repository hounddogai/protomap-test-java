package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementDigestAllowedCodeRule(
        List<String> allowed) implements FallbackRemeasurementDigestRule {
    @Override
    public List<String> check(FallbackRemeasurementDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
