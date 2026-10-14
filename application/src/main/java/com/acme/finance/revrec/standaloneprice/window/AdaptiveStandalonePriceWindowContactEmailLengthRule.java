package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceWindowContactEmailLengthRule(
        int maxLength) implements AdaptiveStandalonePriceWindowRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceWindow item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
