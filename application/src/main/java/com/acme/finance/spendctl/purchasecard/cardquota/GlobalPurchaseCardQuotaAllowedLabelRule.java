package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalPurchaseCardQuotaAllowedLabelRule(List<String> allowed) implements GlobalPurchaseCardQuotaRule {
    @Override
    public List<String> check(GlobalPurchaseCardQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is inconsistent", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
