package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;

public record LenientRightOfUseTierRequiredLabelRule(String message) implements LenientRightOfUseTierRule {
    @Override
    public List<String> check(LenientRightOfUseTier item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
