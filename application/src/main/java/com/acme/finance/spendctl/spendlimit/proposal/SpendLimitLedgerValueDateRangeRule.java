package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitLedgerValueDateRangeRule(int min, int max) implements SpendLimitLedgerRule {
    @Override
    public List<String> check(SpendLimitLedger item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
