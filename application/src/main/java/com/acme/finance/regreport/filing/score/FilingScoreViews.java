package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingScoreViews {
    private FilingScoreViews() {}

    public static FilingScoreView toFilingScoreView(FilingScore item) {
        return new FilingScoreView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getTimezone(), 80),
                item.getFiscalPeriod(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingScoreView> toFilingScoreViews(List<FilingScore> items) {
        List<FilingScoreView> views = new ArrayList<>();
        for (FilingScore item : items) {
            views.add(toFilingScoreView(item));
        }
        return views;
    }

    public static double sumFilingScoreView(FilingScoreView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedUpdatedAt + (double) parsedRevision + (double) parsedGraceDays;
    }
}
