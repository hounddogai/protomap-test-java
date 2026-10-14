package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.List;

public record LenientCollateralDigestRequiredCodeRule(String message) implements LenientCollateralDigestRule {
    @Override
    public List<String> check(LenientCollateralDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
