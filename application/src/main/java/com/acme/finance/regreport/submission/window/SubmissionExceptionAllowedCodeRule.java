package com.acme.finance.regreport.submission.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SubmissionExceptionAllowedCodeRule(List<String> allowed) implements SubmissionExceptionRule {
    @Override
    public List<String> check(SubmissionException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
