package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractReviewCodePrefixRule(String prefix) implements ContractReviewRule {
    @Override
    public List<String> check(ContractReview item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
