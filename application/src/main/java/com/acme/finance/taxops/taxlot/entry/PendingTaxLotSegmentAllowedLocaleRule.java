package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotSegmentAllowedLocaleRule(List<String> allowed) implements PendingTaxLotSegmentRule {
    @Override
    public List<String> check(PendingTaxLotSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is out of range", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
