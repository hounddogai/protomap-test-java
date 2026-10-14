package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StandalonePriceSlotAllowedCodeRule(List<String> allowed) implements StandalonePriceSlotRule {
    @Override
    public List<String> check(StandalonePriceSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
