package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public record DriverAgreementAttemptsRangeRule(int min, int max) implements DriverAgreementRule {
    @Override
    public List<String> check(DriverAgreement item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
