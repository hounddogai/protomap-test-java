package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalFundMetricAllowedFiscalPeriodRule(List<String> allowed) implements RegionalFundMetricRule {
    @Override
    public List<String> check(RegionalFundMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is below minimum", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
