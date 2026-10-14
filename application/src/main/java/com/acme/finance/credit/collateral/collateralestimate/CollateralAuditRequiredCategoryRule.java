package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public record CollateralAuditRequiredCategoryRule(String message) implements CollateralAuditRule {
    @Override
    public List<String> check(CollateralAudit item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
