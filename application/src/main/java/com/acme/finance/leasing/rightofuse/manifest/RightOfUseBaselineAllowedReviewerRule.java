package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RightOfUseBaselineAllowedReviewerRule(List<String> allowed) implements RightOfUseBaselineRule {
    @Override
    public List<String> check(RightOfUseBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is stale", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
