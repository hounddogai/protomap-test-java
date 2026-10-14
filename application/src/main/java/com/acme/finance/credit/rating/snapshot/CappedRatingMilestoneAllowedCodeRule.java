package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedRatingMilestoneAllowedCodeRule(List<String> allowed) implements CappedRatingMilestoneRule {
    @Override
    public List<String> check(CappedRatingMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
