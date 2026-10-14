package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveDriverBaselineAllowedCodeRule(List<String> allowed) implements AdaptiveDriverBaselineRule {
    @Override
    public List<String> check(AdaptiveDriverBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
