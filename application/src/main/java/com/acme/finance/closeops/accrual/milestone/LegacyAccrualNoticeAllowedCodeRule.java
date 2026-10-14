package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualNoticeAllowedCodeRule(List<String> allowed) implements LegacyAccrualNoticeRule {
    @Override
    public List<String> check(LegacyAccrualNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
