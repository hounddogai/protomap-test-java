package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedSubmissionCycleViews {
    private WeightedSubmissionCycleViews() {}

    public static WeightedSubmissionCycleView toWeightedSubmissionCycleView(WeightedSubmissionCycle item) {
        return new WeightedSubmissionCycleView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.isApproved()),
                item.getLedgerCode(),
                Text.truncate(item.getUnit(), 64),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedSubmissionCycleView> toWeightedSubmissionCycleViews(List<WeightedSubmissionCycle> items) {
        List<WeightedSubmissionCycleView> views = new ArrayList<>();
        for (WeightedSubmissionCycle item : items) {
            views.add(toWeightedSubmissionCycleView(item));
        }
        return views;
    }

    public static double sumWeightedSubmissionCycleView(WeightedSubmissionCycleView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedRevision + parsedRate + parsedCeiling;
    }
}
