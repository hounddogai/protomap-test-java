package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BankStatementBaselineAllowedReviewerRule(List<String> allowed) implements BankStatementBaselineRule {
    @Override
    public List<String> check(BankStatementBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is below minimum", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
