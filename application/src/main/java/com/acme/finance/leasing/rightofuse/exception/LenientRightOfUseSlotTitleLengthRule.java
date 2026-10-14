package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record LenientRightOfUseSlotTitleLengthRule(int maxLength) implements LenientRightOfUseSlotRule {
    @Override
    public List<String> check(LenientRightOfUseSlot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
