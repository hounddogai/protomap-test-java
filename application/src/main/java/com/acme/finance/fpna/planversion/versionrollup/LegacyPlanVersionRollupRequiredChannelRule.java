package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionRollupRequiredChannelRule(String message) implements LegacyPlanVersionRollupRule {
    @Override
    public List<String> check(LegacyPlanVersionRollup item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
