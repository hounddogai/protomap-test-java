package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationExceptionAllowedPhoneRule(
        List<String> allowed) implements WeightedAmortizationExceptionRule {
    @Override
    public List<String> check(WeightedAmortizationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is inconsistent", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
