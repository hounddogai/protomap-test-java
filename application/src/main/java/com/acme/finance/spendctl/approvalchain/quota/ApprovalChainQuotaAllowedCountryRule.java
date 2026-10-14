package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainQuotaAllowedCountryRule(List<String> allowed) implements ApprovalChainQuotaRule {
    @Override
    public List<String> check(ApprovalChainQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is duplicated", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
