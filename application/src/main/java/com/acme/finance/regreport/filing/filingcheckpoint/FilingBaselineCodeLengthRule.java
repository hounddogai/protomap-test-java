package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record FilingBaselineCodeLengthRule(int maxLength) implements FilingBaselineRule {
    @Override
    public List<String> check(FilingBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
