package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnBatchAllowedCodeRule(List<String> allowed) implements TaxReturnBatchRule {
    @Override
    public List<String> check(TaxReturnBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
