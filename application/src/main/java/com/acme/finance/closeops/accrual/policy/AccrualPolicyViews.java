package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualPolicyViews {
    private AccrualPolicyViews() {}

    public static AccrualPolicyView toAccrualPolicyView(AccrualPolicy item) {
        return new AccrualPolicyView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getDescription(),
                Text.truncate(item.getLabel(), 80),
                String.valueOf(item.isPinned()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualPolicyView> toAccrualPolicyViews(List<AccrualPolicy> items) {
        List<AccrualPolicyView> views = new ArrayList<>();
        for (AccrualPolicy item : items) {
            views.add(toAccrualPolicyView(item));
        }
        return views;
    }

    public static double sumAccrualPolicyView(AccrualPolicyView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedScore;
    }
}
