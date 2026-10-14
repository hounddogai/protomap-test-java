package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CollateralPlanAllowedInvoiceRefRule(List<String> allowed) implements CollateralPlanRule {
    @Override
    public List<String> check(CollateralPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is inconsistent", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
