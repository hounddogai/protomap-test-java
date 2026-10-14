package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnNoticeAllowedNameRule(List<String> allowed) implements StatutoryReturnNoticeRule {
    @Override
    public List<String> check(StatutoryReturnNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is too long", item.getName())));
        }
        return new ArrayList<>();
    }
}
