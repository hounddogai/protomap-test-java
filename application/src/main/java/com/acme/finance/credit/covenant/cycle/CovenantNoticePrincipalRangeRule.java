package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public record CovenantNoticePrincipalRangeRule(double min, double max) implements CovenantNoticeRule {
    @Override
    public List<String> check(CovenantNotice item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
