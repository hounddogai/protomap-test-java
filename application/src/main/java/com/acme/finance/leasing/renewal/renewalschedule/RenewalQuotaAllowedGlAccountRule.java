package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RenewalQuotaAllowedGlAccountRule(List<String> allowed) implements RenewalQuotaRule {
    @Override
    public List<String> check(RenewalQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is below minimum", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
