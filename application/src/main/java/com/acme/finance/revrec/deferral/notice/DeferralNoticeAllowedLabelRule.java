package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DeferralNoticeAllowedLabelRule(List<String> allowed) implements DeferralNoticeRule {
    @Override
    public List<String> check(DeferralNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is duplicated", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
