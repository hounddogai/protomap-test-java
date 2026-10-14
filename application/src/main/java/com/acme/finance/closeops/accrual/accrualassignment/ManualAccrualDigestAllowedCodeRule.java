package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualAccrualDigestAllowedCodeRule(List<String> allowed) implements ManualAccrualDigestRule {
    @Override
    public List<String> check(ManualAccrualDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
