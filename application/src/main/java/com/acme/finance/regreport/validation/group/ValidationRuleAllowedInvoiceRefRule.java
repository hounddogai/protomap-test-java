package com.acme.finance.regreport.validation.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ValidationRuleAllowedInvoiceRefRule(List<String> allowed) implements ValidationRuleRule {
    @Override
    public List<String> check(ValidationRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is out of range", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
