package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionForecastRequiredLedgerCodeRule(String message) implements ManualPlanVersionForecastRule {
    @Override
    public List<String> check(ManualPlanVersionForecast item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
