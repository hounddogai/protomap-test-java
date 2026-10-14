package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseTierLocaleLengthRule(int maxLength) implements PrimaryRightOfUseTierRule {
    @Override
    public List<String> check(PrimaryRightOfUseTier item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
