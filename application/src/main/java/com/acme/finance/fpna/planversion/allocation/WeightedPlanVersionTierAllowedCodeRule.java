package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedPlanVersionTierAllowedCodeRule(List<String> allowed) implements WeightedPlanVersionTierRule {
    @Override
    public List<String> check(WeightedPlanVersionTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
