package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedRenewalRuleAllowedPhoneRule(List<String> allowed) implements BatchedRenewalRuleRule {
    @Override
    public List<String> check(BatchedRenewalRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is out of range", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
