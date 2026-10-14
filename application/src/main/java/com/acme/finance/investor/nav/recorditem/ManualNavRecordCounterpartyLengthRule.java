package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualNavRecordCounterpartyLengthRule(int maxLength) implements ManualNavRecordRule {
    @Override
    public List<String> check(ManualNavRecord item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
