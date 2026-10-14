package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;

public record CappedRightOfUseSlotEntityCodeLengthRule(int maxLength) implements CappedRightOfUseSlotRule {
    @Override
    public List<String> check(CappedRightOfUseSlot item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
