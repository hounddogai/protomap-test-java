package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionNoticeAllowedReviewerRule(List<String> allowed) implements LegacyPlanVersionNoticeRule {
    @Override
    public List<String> check(LegacyPlanVersionNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is stale", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
