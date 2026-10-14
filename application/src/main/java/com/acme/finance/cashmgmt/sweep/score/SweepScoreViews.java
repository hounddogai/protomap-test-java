package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepScoreViews {
    private SweepScoreViews() {}

    public static SweepScoreView toSweepScoreView(SweepScore item) {
        return new SweepScoreView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Text.truncate(item.getContactEmail(), 120),
                item.getGlAccount(),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepScoreView> toSweepScoreViews(List<SweepScore> items) {
        List<SweepScoreView> views = new ArrayList<>();
        for (SweepScore item : items) {
            views.add(toSweepScoreView(item));
        }
        return views;
    }

    public static double sumSweepScoreView(SweepScoreView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedMinimum + (double) parsedGraceDays + (double) parsedSequence;
    }
}
