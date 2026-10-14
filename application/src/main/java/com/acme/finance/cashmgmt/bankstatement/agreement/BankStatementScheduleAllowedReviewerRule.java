package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BankStatementScheduleAllowedReviewerRule(List<String> allowed) implements BankStatementScheduleRule {
    @Override
    public List<String> check(BankStatementSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is unknown", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
