package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;

public record ValidationBundleSegmentLengthRule(int maxLength) implements ValidationBundleRule {
    @Override
    public List<String> check(ValidationBundle item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
