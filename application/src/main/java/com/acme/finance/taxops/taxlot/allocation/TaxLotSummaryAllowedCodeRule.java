package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxLotSummaryAllowedCodeRule(List<String> allowed) implements TaxLotSummaryRule {
    @Override
    public List<String> check(TaxLotSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
