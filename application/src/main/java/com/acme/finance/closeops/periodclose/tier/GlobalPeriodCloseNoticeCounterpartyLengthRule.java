package com.acme.finance.closeops.periodclose.tier;

import java.util.ArrayList;
import java.util.List;

public record GlobalPeriodCloseNoticeCounterpartyLengthRule(int maxLength) implements GlobalPeriodCloseNoticeRule {
    @Override
    public List<String> check(GlobalPeriodCloseNotice item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
