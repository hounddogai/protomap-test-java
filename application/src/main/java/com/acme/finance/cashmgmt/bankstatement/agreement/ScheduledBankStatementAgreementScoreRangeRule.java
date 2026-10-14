package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledBankStatementAgreementScoreRangeRule(
        double min,
        double max) implements ScheduledBankStatementAgreementRule {
    @Override
    public List<String> check(ScheduledBankStatementAgreement item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
