package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingStandalonePriceTierAllowedCodeRule(
        List<String> allowed) implements PendingStandalonePriceTierRule {
    @Override
    public List<String> check(PendingStandalonePriceTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
