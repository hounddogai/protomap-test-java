package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnRequestAllowedCodeRule(List<String> allowed) implements ScheduledTaxReturnRequestRule {
    @Override
    public List<String> check(ScheduledTaxReturnRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
