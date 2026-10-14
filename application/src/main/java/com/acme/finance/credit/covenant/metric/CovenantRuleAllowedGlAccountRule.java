package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CovenantRuleAllowedGlAccountRule(List<String> allowed) implements CovenantRuleRule {
    @Override
    public List<String> check(CovenantRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is unknown", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
