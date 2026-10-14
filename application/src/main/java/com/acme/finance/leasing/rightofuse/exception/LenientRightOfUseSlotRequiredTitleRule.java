package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record LenientRightOfUseSlotRequiredTitleRule(String message) implements LenientRightOfUseSlotRule {
    @Override
    public List<String> check(LenientRightOfUseSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
