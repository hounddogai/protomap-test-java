package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BankStatementWindowAllowedReviewerRule(List<String> allowed) implements BankStatementWindowRule {
    @Override
    public List<String> check(BankStatementWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is not allowed", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
