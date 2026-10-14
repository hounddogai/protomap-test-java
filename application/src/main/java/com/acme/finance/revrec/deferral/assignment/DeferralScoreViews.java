package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralScoreViews {
    private DeferralScoreViews() {}

    public static DeferralScoreView toDeferralScoreView(DeferralScore item) {
        return new DeferralScoreView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getLocale(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getSequence()),
                item.getDescription(),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getRegion(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralScoreView> toDeferralScoreViews(List<DeferralScore> items) {
        List<DeferralScoreView> views = new ArrayList<>();
        for (DeferralScore item : items) {
            views.add(toDeferralScoreView(item));
        }
        return views;
    }

    public static double sumDeferralScoreView(DeferralScoreView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return (double) parsedValueDate + (double) parsedVersion + parsedFloorValue;
    }
}
