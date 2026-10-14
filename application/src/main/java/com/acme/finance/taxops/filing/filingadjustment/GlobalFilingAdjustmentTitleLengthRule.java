package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingAdjustmentTitleLengthRule(int maxLength) implements GlobalFilingAdjustmentRule {
    @Override
    public List<String> check(GlobalFilingAdjustment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
