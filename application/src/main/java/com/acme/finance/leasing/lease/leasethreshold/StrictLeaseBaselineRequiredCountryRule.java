package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public record StrictLeaseBaselineRequiredCountryRule(String message) implements StrictLeaseBaselineRule {
    @Override
    public List<String> check(StrictLeaseBaseline item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
