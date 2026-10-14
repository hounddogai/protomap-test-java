package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxLotTemplateAllowedNameRule(List<String> allowed) implements TaxLotTemplateRule {
    @Override
    public List<String> check(TaxLotTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
