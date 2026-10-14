package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachNoticeViews {
    private PolicyBreachNoticeViews() {}

    public static PolicyBreachNoticeView toPolicyBreachNoticeView(PolicyBreachNotice item) {
        return new PolicyBreachNoticeView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 80),
                item.getDescription(),
                item.getOwnerId(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachNoticeView> toPolicyBreachNoticeViews(List<PolicyBreachNotice> items) {
        List<PolicyBreachNoticeView> views = new ArrayList<>();
        for (PolicyBreachNotice item : items) {
            views.add(toPolicyBreachNoticeView(item));
        }
        return views;
    }

    public static double sumPolicyBreachNoticeView(PolicyBreachNoticeView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedRetries + (double) parsedValueDate;
    }
}
