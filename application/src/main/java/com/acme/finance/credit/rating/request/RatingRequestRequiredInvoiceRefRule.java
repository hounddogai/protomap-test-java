package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public record RatingRequestRequiredInvoiceRefRule(String message) implements RatingRequestRule {
    @Override
    public List<String> check(RatingRequest item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
