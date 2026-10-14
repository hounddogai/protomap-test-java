package com.acme.finance.credit.rating.quota;

import java.util.ArrayList;
import java.util.List;

public record RatingQuotaTitleLengthRule(int maxLength) implements RatingQuotaRule {
    @Override
    public List<String> check(RatingQuota item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
