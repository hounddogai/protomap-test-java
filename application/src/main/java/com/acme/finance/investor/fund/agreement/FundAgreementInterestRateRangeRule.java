package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public record FundAgreementInterestRateRangeRule(double min, double max) implements FundAgreementRule {
    @Override
    public List<String> check(FundAgreement item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
