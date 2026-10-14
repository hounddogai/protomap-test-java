package com.acme.finance.investor.commitment.commitmenttarget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalCommitmentThresholdViews {
    private SeasonalCommitmentThresholdViews() {}

    public static SeasonalCommitmentThresholdView toSeasonalCommitmentThresholdView(SeasonalCommitmentThreshold item) {
        return new SeasonalCommitmentThresholdView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getReviewer(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getPhone(), 64),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalCommitmentThresholdView> toSeasonalCommitmentThresholdViews(List<SeasonalCommitmentThreshold> items) {
        List<SeasonalCommitmentThresholdView> views = new ArrayList<>();
        for (SeasonalCommitmentThreshold item : items) {
            views.add(toSeasonalCommitmentThresholdView(item));
        }
        return views;
    }

    public static double sumSeasonalCommitmentThresholdView(SeasonalCommitmentThresholdView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedWindowDays + (double) parsedTenorDays + parsedCost;
    }
}
