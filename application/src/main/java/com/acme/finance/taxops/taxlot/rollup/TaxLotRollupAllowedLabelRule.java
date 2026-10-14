package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxLotRollupAllowedLabelRule(List<String> allowed) implements TaxLotRollupRule {
    @Override
    public List<String> check(TaxLotRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is out of range", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
