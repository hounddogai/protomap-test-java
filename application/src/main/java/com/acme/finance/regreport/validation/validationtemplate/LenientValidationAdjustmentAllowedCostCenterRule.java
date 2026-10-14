package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientValidationAdjustmentAllowedCostCenterRule(
        List<String> allowed) implements LenientValidationAdjustmentRule {
    @Override
    public List<String> check(LenientValidationAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is inconsistent", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
