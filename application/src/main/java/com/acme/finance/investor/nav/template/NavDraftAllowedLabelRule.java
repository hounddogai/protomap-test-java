package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NavDraftAllowedLabelRule(List<String> allowed) implements NavDraftRule {
    @Override
    public List<String> check(NavDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is above maximum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
