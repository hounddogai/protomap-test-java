package com.acme.finance.regreport.filing.filingbaseline;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingBaselineCostCenterLengthRule(int maxLength) implements RollingFilingBaselineRule {
    @Override
    public List<String> check(RollingFilingBaseline item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
