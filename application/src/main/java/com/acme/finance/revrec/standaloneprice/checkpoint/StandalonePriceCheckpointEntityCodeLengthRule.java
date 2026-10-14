package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceCheckpointEntityCodeLengthRule(int maxLength) implements StandalonePriceCheckpointRule {
    @Override
    public List<String> check(StandalonePriceCheckpoint item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
