package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceAuditTitleLengthRule(int maxLength) implements StandalonePriceAuditRule {
    @Override
    public List<String> check(StandalonePriceAudit item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
