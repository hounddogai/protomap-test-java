package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VendorSpendPlanAllowedCodeRule(List<String> allowed) implements VendorSpendPlanRule {
    @Override
    public List<String> check(VendorSpendPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
