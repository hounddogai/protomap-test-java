package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseTargetRequiredContactEmailRule(String message) implements RightOfUseTargetRule {
    @Override
    public List<String> check(RightOfUseTarget item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
