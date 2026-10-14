package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CapitalCallQuotaAllowedCodeRule(List<String> allowed) implements CapitalCallQuotaRule {
    @Override
    public List<String> check(CapitalCallQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
