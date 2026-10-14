package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PolicyBreachReviewAllowedLabelRule(List<String> allowed) implements PolicyBreachReviewRule {
    @Override
    public List<String> check(PolicyBreachReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is missing", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
