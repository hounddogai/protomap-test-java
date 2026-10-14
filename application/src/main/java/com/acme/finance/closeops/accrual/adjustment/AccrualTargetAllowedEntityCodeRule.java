package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AccrualTargetAllowedEntityCodeRule(List<String> allowed) implements AccrualTargetRule {
    @Override
    public List<String> check(AccrualTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is out of range", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
