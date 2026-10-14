package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public record TieredContractQuotaTaxRateRangeRule(double min, double max) implements TieredContractQuotaRule {
    @Override
    public List<String> check(TieredContractQuota item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
