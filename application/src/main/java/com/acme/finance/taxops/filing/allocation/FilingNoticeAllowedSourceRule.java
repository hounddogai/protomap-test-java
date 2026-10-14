package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingNoticeAllowedSourceRule(List<String> allowed) implements FilingNoticeRule {
    @Override
    public List<String> check(FilingNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is out of range", item.getSource())));
        }
        return new ArrayList<>();
    }
}
