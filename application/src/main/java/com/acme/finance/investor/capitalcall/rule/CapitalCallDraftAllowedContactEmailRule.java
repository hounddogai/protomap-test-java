package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CapitalCallDraftAllowedContactEmailRule(List<String> allowed) implements CapitalCallDraftRule {
    @Override
    public List<String> check(CapitalCallDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is below minimum", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
