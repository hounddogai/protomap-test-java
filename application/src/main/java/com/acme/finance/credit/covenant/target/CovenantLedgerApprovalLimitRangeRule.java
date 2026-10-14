package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;

public record CovenantLedgerApprovalLimitRangeRule(double min, double max) implements CovenantLedgerRule {
    @Override
    public List<String> check(CovenantLedger item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
