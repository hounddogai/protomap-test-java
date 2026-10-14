package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRatingMilestoneViews {
    private CappedRatingMilestoneViews() {}

    public static CappedRatingMilestoneView toCappedRatingMilestoneView(CappedRatingMilestone item) {
        return new CappedRatingMilestoneView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getCostCenter(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getLimit()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedRatingMilestoneView> toCappedRatingMilestoneViews(List<CappedRatingMilestone> items) {
        List<CappedRatingMilestoneView> views = new ArrayList<>();
        for (CappedRatingMilestone item : items) {
            views.add(toCappedRatingMilestoneView(item));
        }
        return views;
    }

    public static double sumCappedRatingMilestoneView(CappedRatingMilestoneView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedPriority + parsedApprovalLimit + (double) parsedBatchSize;
    }
}
