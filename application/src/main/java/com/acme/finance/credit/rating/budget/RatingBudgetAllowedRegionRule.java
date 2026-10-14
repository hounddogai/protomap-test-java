package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RatingBudgetAllowedRegionRule(List<String> allowed) implements RatingBudgetRule {
    @Override
    public List<String> check(RatingBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is blocked", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
