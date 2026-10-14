package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record FilingSegmentCodeLengthRule(int maxLength) implements FilingSegmentRule {
    @Override
    public List<String> check(FilingSegment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
