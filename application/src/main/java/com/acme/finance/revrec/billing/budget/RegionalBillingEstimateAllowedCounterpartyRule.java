package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalBillingEstimateAllowedCounterpartyRule(
        List<String> allowed) implements RegionalBillingEstimateRule {
    @Override
    public List<String> check(RegionalBillingEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is below minimum", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
