package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;

public record RenewalSegmentCodeLengthRule(int maxLength) implements RenewalSegmentRule {
    @Override
    public List<String> check(RenewalSegment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
