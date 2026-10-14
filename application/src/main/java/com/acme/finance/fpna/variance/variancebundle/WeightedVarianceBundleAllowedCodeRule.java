package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedVarianceBundleAllowedCodeRule(List<String> allowed) implements WeightedVarianceBundleRule {
    @Override
    public List<String> check(WeightedVarianceBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
