package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingBaselineNameLengthRule(int maxLength) implements CappedFilingBaselineRule {
    @Override
    public List<String> check(CappedFilingBaseline item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
