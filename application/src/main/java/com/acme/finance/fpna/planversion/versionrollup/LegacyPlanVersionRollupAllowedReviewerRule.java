package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionRollupAllowedReviewerRule(List<String> allowed) implements LegacyPlanVersionRollupRule {
    @Override
    public List<String> check(LegacyPlanVersionRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is missing", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
