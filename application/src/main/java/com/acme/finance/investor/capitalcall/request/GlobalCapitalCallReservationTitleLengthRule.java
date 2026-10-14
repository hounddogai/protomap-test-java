package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalCapitalCallReservationTitleLengthRule(int maxLength) implements GlobalCapitalCallReservationRule {
    @Override
    public List<String> check(GlobalCapitalCallReservation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
