package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WithholdingExceptionAllowedSourceRule(List<String> allowed) implements WithholdingExceptionRule {
    @Override
    public List<String> check(WithholdingException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is blocked", item.getSource())));
        }
        return new ArrayList<>();
    }
}
