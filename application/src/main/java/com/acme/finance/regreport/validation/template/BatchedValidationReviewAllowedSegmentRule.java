package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedValidationReviewAllowedSegmentRule(List<String> allowed) implements BatchedValidationReviewRule {
    @Override
    public List<String> check(BatchedValidationReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is missing", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
