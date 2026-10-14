package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.ArrayList;
import java.util.List;

public record RollingCapitalCallEstimateNotesLengthRule(int maxLength) implements RollingCapitalCallEstimateRule {
    @Override
    public List<String> check(RollingCapitalCallEstimate item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
