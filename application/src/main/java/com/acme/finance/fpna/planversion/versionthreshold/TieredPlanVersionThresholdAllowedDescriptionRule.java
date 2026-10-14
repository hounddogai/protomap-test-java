package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionThresholdAllowedDescriptionRule(
        List<String> allowed) implements TieredPlanVersionThresholdRule {
    @Override
    public List<String> check(TieredPlanVersionThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is too long", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
