package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public record ContractForecastVisibleGuardRule(int limit) implements ContractForecastRule {
    @Override
    public List<String> check(ContractForecast item) {
        if (item.isVisible() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while visible", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
