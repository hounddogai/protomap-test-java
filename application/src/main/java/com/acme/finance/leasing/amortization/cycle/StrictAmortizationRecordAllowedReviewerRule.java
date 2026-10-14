package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictAmortizationRecordAllowedReviewerRule(
        List<String> allowed) implements StrictAmortizationRecordRule {
    @Override
    public List<String> check(StrictAmortizationRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is above maximum", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
