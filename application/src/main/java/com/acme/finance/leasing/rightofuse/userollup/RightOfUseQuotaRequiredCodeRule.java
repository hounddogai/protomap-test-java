package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseQuotaRequiredCodeRule(String message) implements RightOfUseQuotaRule {
    @Override
    public List<String> check(RightOfUseQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
