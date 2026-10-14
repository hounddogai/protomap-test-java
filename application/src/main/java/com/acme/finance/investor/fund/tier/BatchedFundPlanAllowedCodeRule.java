package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedFundPlanAllowedCodeRule(List<String> allowed) implements BatchedFundPlanRule {
    @Override
    public List<String> check(BatchedFundPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
