package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseDraftCategoryLengthRule(int maxLength) implements RightOfUseDraftRule {
    @Override
    public List<String> check(RightOfUseDraft item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
