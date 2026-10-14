package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public record CollateralNoticeRequiredLabelRule(String message) implements CollateralNoticeRule {
    @Override
    public List<String> check(CollateralNotice item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
