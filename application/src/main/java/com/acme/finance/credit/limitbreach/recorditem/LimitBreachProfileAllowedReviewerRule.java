package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LimitBreachProfileAllowedReviewerRule(List<String> allowed) implements LimitBreachProfileRule {
    @Override
    public List<String> check(LimitBreachProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is inconsistent", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
