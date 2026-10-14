package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ManualAccrualWindowPinnedGuardRule(double limit) implements ManualAccrualWindowRule {
    @Override
    public List<String> check(ManualAccrualWindow item) {
        if (item.isPinned() && item.getRatio() > limit) {
            return new ArrayList<>(List.of(String.format("ratio %s exceeds %s while pinned", item.getRatio(), limit)));
        }
        return new ArrayList<>();
    }
}
