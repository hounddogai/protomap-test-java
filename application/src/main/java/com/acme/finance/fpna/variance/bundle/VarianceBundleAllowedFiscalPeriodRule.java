package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VarianceBundleAllowedFiscalPeriodRule(List<String> allowed) implements VarianceBundleRule {
    @Override
    public List<String> check(VarianceBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is expired", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
