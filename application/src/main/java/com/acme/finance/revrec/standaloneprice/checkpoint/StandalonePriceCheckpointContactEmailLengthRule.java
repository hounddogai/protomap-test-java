package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceCheckpointContactEmailLengthRule(int maxLength) implements StandalonePriceCheckpointRule {
    @Override
    public List<String> check(StandalonePriceCheckpoint item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
