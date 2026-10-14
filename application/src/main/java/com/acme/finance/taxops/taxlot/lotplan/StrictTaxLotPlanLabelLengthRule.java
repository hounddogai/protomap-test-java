package com.acme.finance.taxops.taxlot.lotplan;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxLotPlanLabelLengthRule(int maxLength) implements StrictTaxLotPlanRule {
    @Override
    public List<String> check(StrictTaxLotPlan item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
