package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallPolicySegmentLengthRule(int maxLength) implements CapitalCallPolicyRule {
    @Override
    public List<String> check(CapitalCallPolicy item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
