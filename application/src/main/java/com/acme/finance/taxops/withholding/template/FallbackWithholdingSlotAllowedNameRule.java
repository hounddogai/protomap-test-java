package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackWithholdingSlotAllowedNameRule(List<String> allowed) implements FallbackWithholdingSlotRule {
    @Override
    public List<String> check(FallbackWithholdingSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
