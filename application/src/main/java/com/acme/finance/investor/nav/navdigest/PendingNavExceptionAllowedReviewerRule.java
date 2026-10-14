package com.acme.finance.investor.nav.navdigest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingNavExceptionAllowedReviewerRule(List<String> allowed) implements PendingNavExceptionRule {
    @Override
    public List<String> check(PendingNavException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is expired", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
