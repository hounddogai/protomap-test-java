package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ConsolidationExceptionAllowedContactEmailRule(
        List<String> allowed) implements ConsolidationExceptionRule {
    @Override
    public List<String> check(ConsolidationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is out of range", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
