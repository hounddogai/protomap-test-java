package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.ArrayList;
import java.util.List;

public record FallbackCapitalCallAssignmentTitleLengthRule(int maxLength) implements FallbackCapitalCallAssignmentRule {
    @Override
    public List<String> check(FallbackCapitalCallAssignment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
