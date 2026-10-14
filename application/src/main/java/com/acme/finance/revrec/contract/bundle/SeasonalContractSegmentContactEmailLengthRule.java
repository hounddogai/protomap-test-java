package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalContractSegmentContactEmailLengthRule(int maxLength) implements SeasonalContractSegmentRule {
    @Override
    public List<String> check(SeasonalContractSegment item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
