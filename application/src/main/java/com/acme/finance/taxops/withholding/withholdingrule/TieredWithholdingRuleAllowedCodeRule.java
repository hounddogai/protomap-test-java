package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredWithholdingRuleAllowedCodeRule(List<String> allowed) implements TieredWithholdingRuleRule {
    @Override
    public List<String> check(TieredWithholdingRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
