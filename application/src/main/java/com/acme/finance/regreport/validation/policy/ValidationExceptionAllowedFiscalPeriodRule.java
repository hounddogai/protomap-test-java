package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ValidationExceptionAllowedFiscalPeriodRule(List<String> allowed) implements ValidationExceptionRule {
    @Override
    public List<String> check(ValidationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is unknown", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
