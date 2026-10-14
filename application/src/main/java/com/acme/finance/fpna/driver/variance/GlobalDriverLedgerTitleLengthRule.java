package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverLedgerTitleLengthRule(int maxLength) implements GlobalDriverLedgerRule {
    @Override
    public List<String> check(GlobalDriverLedger item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
