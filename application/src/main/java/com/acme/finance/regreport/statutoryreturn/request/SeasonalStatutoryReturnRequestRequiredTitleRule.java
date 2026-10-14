package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnRequestRequiredTitleRule(
        String message) implements SeasonalStatutoryReturnRequestRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
