package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseQuotaAllowedGlAccountRule(List<String> allowed) implements PrimaryRightOfUseQuotaRule {
    @Override
    public List<String> check(PrimaryRightOfUseQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is above maximum", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
