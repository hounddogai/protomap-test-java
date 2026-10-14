package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StandalonePriceClaimAllowedCodeRule(List<String> allowed) implements StandalonePriceClaimRule {
    @Override
    public List<String> check(StandalonePriceClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
