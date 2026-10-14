package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxLotSegmentAllowedLabelRule(List<String> allowed) implements TaxLotSegmentRule {
    @Override
    public List<String> check(TaxLotSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is stale", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
