package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public record RenewalBundleRequiredLedgerCodeRule(String message) implements RenewalBundleRule {
    @Override
    public List<String> check(RenewalBundle item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
