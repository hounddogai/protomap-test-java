package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BankStatementVarianceAllowedRegionRule(List<String> allowed) implements BankStatementVarianceRule {
    @Override
    public List<String> check(BankStatementVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is unknown", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
