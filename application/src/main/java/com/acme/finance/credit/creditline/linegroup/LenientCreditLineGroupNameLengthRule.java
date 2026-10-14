package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;

public record LenientCreditLineGroupNameLengthRule(int maxLength) implements LenientCreditLineGroupRule {
    @Override
    public List<String> check(LenientCreditLineGroup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
