package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ExposureNoticeAllowedTitleRule(List<String> allowed) implements ExposureNoticeRule {
    @Override
    public List<String> check(ExposureNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is duplicated", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
