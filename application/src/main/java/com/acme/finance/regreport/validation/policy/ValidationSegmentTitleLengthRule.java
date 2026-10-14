package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;

public record ValidationSegmentTitleLengthRule(int maxLength) implements ValidationSegmentRule {
    @Override
    public List<String> check(ValidationSegment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
