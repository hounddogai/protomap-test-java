package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualNavRecordCodeLengthRule(int maxLength) implements ManualNavRecordRule {
    @Override
    public List<String> check(ManualNavRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
