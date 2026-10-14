package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledTaxReturnReviewCodePrefixRule(String prefix) implements ScheduledTaxReturnReviewRule {
    @Override
    public List<String> check(ScheduledTaxReturnReview item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
