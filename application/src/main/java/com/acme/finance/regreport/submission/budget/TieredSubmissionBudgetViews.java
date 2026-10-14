package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredSubmissionBudgetViews {
    private TieredSubmissionBudgetViews() {}

    public static TieredSubmissionBudgetView toTieredSubmissionBudgetView(TieredSubmissionBudget item) {
        return new TieredSubmissionBudgetView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Text.truncate(item.getSegment(), 40),
                String.valueOf(item.isActive()),
                item.getContactEmail(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredSubmissionBudgetView> toTieredSubmissionBudgetViews(List<TieredSubmissionBudget> items) {
        List<TieredSubmissionBudgetView> views = new ArrayList<>();
        for (TieredSubmissionBudget item : items) {
            views.add(toTieredSubmissionBudgetView(item));
        }
        return views;
    }

    public static double sumTieredSubmissionBudgetView(TieredSubmissionBudgetView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedDurationMinutes + parsedAmount + parsedDiscount;
    }
}
