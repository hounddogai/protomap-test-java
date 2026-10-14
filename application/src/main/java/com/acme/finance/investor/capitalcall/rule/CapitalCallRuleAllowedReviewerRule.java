package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CapitalCallRuleAllowedReviewerRule(List<String> allowed) implements CapitalCallRuleRule {
    @Override
    public List<String> check(CapitalCallRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is blocked", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
