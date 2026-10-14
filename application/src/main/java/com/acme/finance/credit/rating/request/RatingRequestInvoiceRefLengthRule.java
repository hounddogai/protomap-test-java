package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public record RatingRequestInvoiceRefLengthRule(int maxLength) implements RatingRequestRule {
    @Override
    public List<String> check(RatingRequest item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
