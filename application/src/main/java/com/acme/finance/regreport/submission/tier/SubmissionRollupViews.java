package com.acme.finance.regreport.submission.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionRollupViews {
    private SubmissionRollupViews() {}

    public static SubmissionRollupView toSubmissionRollupView(SubmissionRollup item) {
        return new SubmissionRollupView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getEntityCode(),
                Integer.toString(item.getGraceDays()),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getPhone(),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionRollupView> toSubmissionRollupViews(List<SubmissionRollup> items) {
        List<SubmissionRollupView> views = new ArrayList<>();
        for (SubmissionRollup item : items) {
            views.add(toSubmissionRollupView(item));
        }
        return views;
    }

    public static double sumSubmissionRollupView(SubmissionRollupView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedRate + parsedApprovalLimit + (double) parsedGraceDays;
    }
}
