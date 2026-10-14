package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.List;

public record ExposureEntryContactEmailLengthRule(int maxLength) implements ExposureEntryRule {
    @Override
    public List<String> check(ExposureEntry item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
