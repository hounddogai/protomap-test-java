package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalCapitalCallReservationRequiredLocaleRule(
        String message) implements GlobalCapitalCallReservationRule {
    @Override
    public List<String> check(GlobalCapitalCallReservation item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
