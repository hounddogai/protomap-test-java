package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public record ExposureRequestLabelLengthRule(int maxLength) implements ExposureRequestRule {
    @Override
    public List<String> check(ExposureRequest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
