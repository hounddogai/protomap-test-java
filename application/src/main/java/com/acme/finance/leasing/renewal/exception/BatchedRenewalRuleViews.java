package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedRenewalRuleViews {
    private BatchedRenewalRuleViews() {}

    public static BatchedRenewalRuleView toBatchedRenewalRuleView(BatchedRenewalRule item) {
        return new BatchedRenewalRuleView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getSummary(),
                item.getPhone(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedRenewalRuleView> toBatchedRenewalRuleViews(List<BatchedRenewalRule> items) {
        List<BatchedRenewalRuleView> views = new ArrayList<>();
        for (BatchedRenewalRule item : items) {
            views.add(toBatchedRenewalRuleView(item));
        }
        return views;
    }

    public static double sumBatchedRenewalRuleView(BatchedRenewalRuleView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedEndsAt + parsedRatio;
    }
}
