package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FundPlanAllowedFiscalPeriodRule(List<String> allowed) implements FundPlanRule {
    @Override
    public List<String> check(FundPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is blocked", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
