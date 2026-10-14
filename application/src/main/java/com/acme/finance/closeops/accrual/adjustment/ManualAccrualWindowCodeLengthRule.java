package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ManualAccrualWindowCodeLengthRule(int maxLength) implements ManualAccrualWindowRule {
    @Override
    public List<String> check(ManualAccrualWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
