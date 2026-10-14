package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record ManualCreditLineGroupNameLengthRule(int maxLength) implements ManualCreditLineGroupRule {
    @Override
    public List<String> check(ManualCreditLineGroup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
