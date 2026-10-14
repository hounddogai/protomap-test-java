package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record EliminationSlotAllowedCodeRule(List<String> allowed) implements EliminationSlotRule {
    @Override
    public List<String> check(EliminationSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
