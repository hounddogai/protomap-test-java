package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalBillingNoticeAllowedGlAccountRule(List<String> allowed) implements RegionalBillingNoticeRule {
    @Override
    public List<String> check(RegionalBillingNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is stale", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
