package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackRightOfUseSegmentViews {
    private FallbackRightOfUseSegmentViews() {}

    public static FallbackRightOfUseSegmentView toFallbackRightOfUseSegmentView(FallbackRightOfUseSegment item) {
        return new FallbackRightOfUseSegmentView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getRegion(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackRightOfUseSegmentView> toFallbackRightOfUseSegmentViews(List<FallbackRightOfUseSegment> items) {
        List<FallbackRightOfUseSegmentView> views = new ArrayList<>();
        for (FallbackRightOfUseSegment item : items) {
            views.add(toFallbackRightOfUseSegmentView(item));
        }
        return views;
    }

    public static double sumFallbackRightOfUseSegmentView(FallbackRightOfUseSegmentView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedScore = Double.parseDouble(view.score());
        return parsedFxRate + parsedMinimum + parsedScore;
    }
}
