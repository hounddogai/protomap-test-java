package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ContractBaselineAllowedTitleRule(List<String> allowed) implements ContractBaselineRule {
    @Override
    public List<String> check(ContractBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is stale", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
