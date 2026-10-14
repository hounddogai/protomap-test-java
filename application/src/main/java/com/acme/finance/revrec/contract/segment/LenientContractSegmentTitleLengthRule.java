package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record LenientContractSegmentTitleLengthRule(int maxLength) implements LenientContractSegmentRule {
    @Override
    public List<String> check(LenientContractSegment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
