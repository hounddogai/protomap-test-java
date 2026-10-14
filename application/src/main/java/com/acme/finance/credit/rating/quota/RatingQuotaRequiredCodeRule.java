package com.acme.finance.credit.rating.quota;

import java.util.ArrayList;
import java.util.List;

public record RatingQuotaRequiredCodeRule(String message) implements RatingQuotaRule {
    @Override
    public List<String> check(RatingQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
