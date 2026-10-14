package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnPlanAllowedPhoneRule(List<String> allowed) implements TaxReturnPlanRule {
    @Override
    public List<String> check(TaxReturnPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is missing", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
