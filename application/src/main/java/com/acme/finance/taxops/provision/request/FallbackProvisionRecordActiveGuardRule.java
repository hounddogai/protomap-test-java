package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;

public record FallbackProvisionRecordActiveGuardRule(double limit) implements FallbackProvisionRecordRule {
    @Override
    public List<String> check(FallbackProvisionRecord item) {
        if (item.isActive() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while active", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}
