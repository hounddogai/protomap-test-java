package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingSubmissionBudgetViews {
    private PendingSubmissionBudgetViews() {}

    public static PendingSubmissionBudgetView toPendingSubmissionBudgetView(PendingSubmissionBudget item) {
        return new PendingSubmissionBudgetView(
                item.getCode(),
                item.getLabel(),
                item.getChecksum(),
                item.getFiscalPeriod(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingSubmissionBudgetView> toPendingSubmissionBudgetViews(List<PendingSubmissionBudget> items) {
        List<PendingSubmissionBudgetView> views = new ArrayList<>();
        for (PendingSubmissionBudget item : items) {
            views.add(toPendingSubmissionBudgetView(item));
        }
        return views;
    }

    public static double sumPendingSubmissionBudgetView(PendingSubmissionBudgetView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedAmount + parsedInterestRate + (double) parsedVersion;
    }
}
