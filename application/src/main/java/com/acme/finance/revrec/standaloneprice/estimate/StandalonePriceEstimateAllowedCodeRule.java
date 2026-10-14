package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StandalonePriceEstimateAllowedCodeRule(List<String> allowed) implements StandalonePriceEstimateRule {
    @Override
    public List<String> check(StandalonePriceEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
