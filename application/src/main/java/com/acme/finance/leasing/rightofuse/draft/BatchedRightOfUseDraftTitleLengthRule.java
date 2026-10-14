package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;

public record BatchedRightOfUseDraftTitleLengthRule(int maxLength) implements BatchedRightOfUseDraftRule {
    @Override
    public List<String> check(BatchedRightOfUseDraft item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
