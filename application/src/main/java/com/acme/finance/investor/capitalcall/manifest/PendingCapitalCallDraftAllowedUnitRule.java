package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingCapitalCallDraftAllowedUnitRule(List<String> allowed) implements PendingCapitalCallDraftRule {
    @Override
    public List<String> check(PendingCapitalCallDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is unknown", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
