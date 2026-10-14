package com.acme.finance.regreport.filing.filingbaseline;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingBatchTitleLengthRule(int maxLength) implements CappedFilingBatchRule {
    @Override
    public List<String> check(CappedFilingBatch item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
