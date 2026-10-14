package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalContractSegmentViews {
    private SeasonalContractSegmentViews() {}

    public static SeasonalContractSegmentView toSeasonalContractSegmentView(SeasonalContractSegment item) {
        return new SeasonalContractSegmentView(
                item.getCode(),
                item.getLabel(),
                item.getContactEmail(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getUnit(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalContractSegmentView> toSeasonalContractSegmentViews(List<SeasonalContractSegment> items) {
        List<SeasonalContractSegmentView> views = new ArrayList<>();
        for (SeasonalContractSegment item : items) {
            views.add(toSeasonalContractSegmentView(item));
        }
        return views;
    }

    public static double sumSeasonalContractSegmentView(SeasonalContractSegmentView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedScore = Double.parseDouble(view.scoreText());
        return (double) parsedRevision + parsedRatio + parsedScore;
    }
}
