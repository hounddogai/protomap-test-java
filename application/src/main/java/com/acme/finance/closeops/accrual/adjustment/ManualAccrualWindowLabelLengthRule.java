package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ManualAccrualWindowLabelLengthRule(int maxLength) implements ManualAccrualWindowRule {
    @Override
    public List<String> check(ManualAccrualWindow item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
