package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalFilingEstimateAllowedCostCenterRule(List<String> allowed) implements RegionalFilingEstimateRule {
    @Override
    public List<String> check(RegionalFilingEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is not allowed", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
