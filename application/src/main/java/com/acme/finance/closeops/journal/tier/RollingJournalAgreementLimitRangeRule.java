package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalAgreementLimitRangeRule(int min, int max) implements RollingJournalAgreementRule {
    @Override
    public List<String> check(RollingJournalAgreement item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
