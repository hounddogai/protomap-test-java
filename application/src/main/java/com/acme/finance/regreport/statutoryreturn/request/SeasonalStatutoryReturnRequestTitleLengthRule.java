package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnRequestTitleLengthRule(
        int maxLength) implements SeasonalStatutoryReturnRequestRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnRequest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
