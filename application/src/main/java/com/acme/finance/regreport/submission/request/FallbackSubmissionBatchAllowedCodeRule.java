package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackSubmissionBatchAllowedCodeRule(List<String> allowed) implements FallbackSubmissionBatchRule {
    @Override
    public List<String> check(FallbackSubmissionBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
