package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceScoreCodeLengthRule(int maxLength) implements StandalonePriceScoreRule {
    @Override
    public List<String> check(StandalonePriceScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
