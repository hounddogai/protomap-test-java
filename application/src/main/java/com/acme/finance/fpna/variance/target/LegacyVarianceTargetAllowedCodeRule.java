package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceTargetAllowedCodeRule(List<String> allowed) implements LegacyVarianceTargetRule {
    @Override
    public List<String> check(LegacyVarianceTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
