package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientBankStatementProfileVisibleGuardRule(double limit) implements LenientBankStatementProfileRule {
    @Override
    public List<String> check(LenientBankStatementProfile item) {
        if (item.isVisible() && item.getRatio() > limit) {
            return new ArrayList<>(List.of(String.format("ratio %s exceeds %s while visible", item.getRatio(), limit)));
        }
        return new ArrayList<>();
    }
}
