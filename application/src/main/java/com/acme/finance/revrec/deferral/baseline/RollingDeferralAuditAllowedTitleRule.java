package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingDeferralAuditAllowedTitleRule(List<String> allowed) implements RollingDeferralAuditRule {
    @Override
    public List<String> check(RollingDeferralAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is out of range", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
