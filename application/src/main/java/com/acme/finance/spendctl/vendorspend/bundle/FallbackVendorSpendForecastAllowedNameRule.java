package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackVendorSpendForecastAllowedNameRule(
        List<String> allowed) implements FallbackVendorSpendForecastRule {
    @Override
    public List<String> check(FallbackVendorSpendForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is inconsistent", item.getName())));
        }
        return new ArrayList<>();
    }
}
