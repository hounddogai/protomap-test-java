package com.acme.finance.fpna.driver.driveragreement;

import java.util.ArrayList;
import java.util.List;

public record CappedDriverAgreementUpdatedAtRangeRule(int min, int max) implements CappedDriverAgreementRule {
    @Override
    public List<String> check(CappedDriverAgreement item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
