package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingBaselineCodeLengthRule(int maxLength) implements CappedFilingBaselineRule {
    @Override
    public List<String> check(CappedFilingBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
