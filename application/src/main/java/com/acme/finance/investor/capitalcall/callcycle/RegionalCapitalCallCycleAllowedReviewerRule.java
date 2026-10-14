package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalCapitalCallCycleAllowedReviewerRule(
        List<String> allowed) implements RegionalCapitalCallCycleRule {
    @Override
    public List<String> check(RegionalCapitalCallCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is duplicated", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
