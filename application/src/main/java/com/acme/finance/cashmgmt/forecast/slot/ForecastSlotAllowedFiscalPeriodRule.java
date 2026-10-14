package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ForecastSlotAllowedFiscalPeriodRule(List<String> allowed) implements ForecastSlotRule {
    @Override
    public List<String> check(ForecastSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is missing", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
