package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SubmissionSnapshotAllowedNameRule(List<String> allowed) implements SubmissionSnapshotRule {
    @Override
    public List<String> check(SubmissionSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
