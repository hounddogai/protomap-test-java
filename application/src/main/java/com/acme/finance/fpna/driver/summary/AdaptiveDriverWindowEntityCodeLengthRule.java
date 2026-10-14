package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDriverWindowEntityCodeLengthRule(int maxLength) implements AdaptiveDriverWindowRule {
    @Override
    public List<String> check(AdaptiveDriverWindow item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
