package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedStandalonePriceClaimAllowedCodeRule(
        List<String> allowed) implements BatchedStandalonePriceClaimRule {
    @Override
    public List<String> check(BatchedStandalonePriceClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
