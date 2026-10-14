package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return notice. */
public record StatutoryReturnNoticeValidator(List<StatutoryReturnNoticeRule> rules) {
    public List<String> validate(StatutoryReturnNotice item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnNoticeRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
