package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record DeferralWindowCodeLengthRule(int maxLength) implements DeferralWindowRule {
    @Override
    public List<String> check(DeferralWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
