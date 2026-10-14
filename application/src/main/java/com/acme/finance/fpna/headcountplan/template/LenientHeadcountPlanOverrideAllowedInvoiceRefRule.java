package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientHeadcountPlanOverrideAllowedInvoiceRefRule(
        List<String> allowed) implements LenientHeadcountPlanOverrideRule {
    @Override
    public List<String> check(LenientHeadcountPlanOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is stale", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
