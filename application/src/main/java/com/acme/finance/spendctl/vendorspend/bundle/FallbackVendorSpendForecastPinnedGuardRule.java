package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackVendorSpendForecastPinnedGuardRule(int limit) implements FallbackVendorSpendForecastRule {
    @Override
    public List<String> check(FallbackVendorSpendForecast item) {
        if (item.isPinned() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while pinned", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
