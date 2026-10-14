package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualNexusRecordRequiredFiscalPeriodRule(String message) implements ManualNexusRecordRule {
    @Override
    public List<String> check(ManualNexusRecord item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
