package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record CappedNavGroupSegmentLengthRule(int maxLength) implements CappedNavGroupRule {
    @Override
    public List<String> check(CappedNavGroup item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
