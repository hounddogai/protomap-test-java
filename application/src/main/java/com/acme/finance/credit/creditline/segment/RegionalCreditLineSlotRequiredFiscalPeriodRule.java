package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record RegionalCreditLineSlotRequiredFiscalPeriodRule(String message) implements RegionalCreditLineSlotRule {
    @Override
    public List<String> check(RegionalCreditLineSlot item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
