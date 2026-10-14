package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.List;

public record ProvisionSnapshotRequiredCurrencyRule(String message) implements ProvisionSnapshotRule {
    @Override
    public List<String> check(ProvisionSnapshot item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
