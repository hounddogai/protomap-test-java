package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;

public record CovenantAgreementValueDateRangeRule(int min, int max) implements CovenantAgreementRule {
    @Override
    public List<String> check(CovenantAgreement item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
