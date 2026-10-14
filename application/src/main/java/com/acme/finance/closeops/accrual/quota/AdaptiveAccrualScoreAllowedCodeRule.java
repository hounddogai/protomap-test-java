package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualScoreAllowedCodeRule(List<String> allowed) implements AdaptiveAccrualScoreRule {
    @Override
    public List<String> check(AdaptiveAccrualScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
