package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryVarianceThresholdViews {
    private PrimaryVarianceThresholdViews() {}

    public static PrimaryVarianceThresholdView toPrimaryVarianceThresholdView(PrimaryVarianceThreshold item) {
        return new PrimaryVarianceThresholdView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getContactEmail(), 80),
                Integer.toString(item.getSequence()),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryVarianceThresholdView> toPrimaryVarianceThresholdViews(List<PrimaryVarianceThreshold> items) {
        List<PrimaryVarianceThresholdView> views = new ArrayList<>();
        for (PrimaryVarianceThreshold item : items) {
            views.add(toPrimaryVarianceThresholdView(item));
        }
        return views;
    }

    public static double sumPrimaryVarianceThresholdView(PrimaryVarianceThresholdView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedRevision + parsedInterestRate + (double) parsedSequence;
    }
}
