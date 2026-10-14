package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseRollupRequiredCountryRule(String message) implements ManualLeaseRollupRule {
    @Override
    public List<String> check(ManualLeaseRollup item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
