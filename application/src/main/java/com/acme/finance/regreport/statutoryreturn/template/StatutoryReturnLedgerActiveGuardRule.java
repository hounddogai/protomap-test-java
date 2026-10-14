package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnLedgerActiveGuardRule(double limit) implements StatutoryReturnLedgerRule {
    @Override
    public List<String> check(StatutoryReturnLedger item) {
        if (item.isActive() && item.getDiscount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("discount %s exceeds %s while active", item.getDiscount(), limit)));
        }
        return new ArrayList<>();
    }
}
