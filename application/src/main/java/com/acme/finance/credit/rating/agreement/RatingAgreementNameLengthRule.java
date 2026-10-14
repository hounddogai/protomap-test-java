package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.List;

public record RatingAgreementNameLengthRule(int maxLength) implements RatingAgreementRule {
    @Override
    public List<String> check(RatingAgreement item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
