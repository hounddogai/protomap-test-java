package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.List;

public record RatingGroupRequiredContactEmailRule(String message) implements RatingGroupRule {
    @Override
    public List<String> check(RatingGroup item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
