package com.acme.finance.taxops.withholding.profile;

import java.util.ArrayList;
import java.util.List;

public record WithholdingRollupContactEmailLengthRule(int maxLength) implements WithholdingRollupRule {
    @Override
    public List<String> check(WithholdingRollup item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
