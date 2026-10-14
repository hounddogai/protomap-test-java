package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceScoreAllowedCodeRule(
        List<String> allowed) implements PrimaryStandalonePriceScoreRule {
    @Override
    public List<String> check(PrimaryStandalonePriceScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
