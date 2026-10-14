package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StandalonePriceScoreAllowedLocaleRule(List<String> allowed) implements StandalonePriceScoreRule {
    @Override
    public List<String> check(StandalonePriceScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is expired", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
