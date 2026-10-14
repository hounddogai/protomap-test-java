package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.List;

public record LenientCollateralDigestRequiredLabelRule(String message) implements LenientCollateralDigestRule {
    @Override
    public List<String> check(LenientCollateralDigest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
