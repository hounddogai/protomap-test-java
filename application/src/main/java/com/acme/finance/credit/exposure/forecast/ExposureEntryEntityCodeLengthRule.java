package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.List;

public record ExposureEntryEntityCodeLengthRule(int maxLength) implements ExposureEntryRule {
    @Override
    public List<String> check(ExposureEntry item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
