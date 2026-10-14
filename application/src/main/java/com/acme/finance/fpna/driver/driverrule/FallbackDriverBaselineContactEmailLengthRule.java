package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;

public record FallbackDriverBaselineContactEmailLengthRule(int maxLength) implements FallbackDriverBaselineRule {
    @Override
    public List<String> check(FallbackDriverBaseline item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
