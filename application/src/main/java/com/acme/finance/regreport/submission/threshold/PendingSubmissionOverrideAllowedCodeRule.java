package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionOverrideAllowedCodeRule(List<String> allowed) implements PendingSubmissionOverrideRule {
    @Override
    public List<String> check(PendingSubmissionOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
