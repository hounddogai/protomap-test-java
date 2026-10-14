package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LeaseTemplateAllowedGlAccountRule(List<String> allowed) implements LeaseTemplateRule {
    @Override
    public List<String> check(LeaseTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is duplicated", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
