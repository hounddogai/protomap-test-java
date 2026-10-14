package com.acme.finance.taxops.withholding.profile;

import java.util.ArrayList;
import java.util.List;

public record WithholdingRollupCodeLengthRule(int maxLength) implements WithholdingRollupRule {
    @Override
    public List<String> check(WithholdingRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
