package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralScoreViews {
    private CollateralScoreViews() {}

    public static CollateralScoreView toCollateralScoreView(CollateralScore item) {
        return new CollateralScoreView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getValueDate()),
                item.getPhone(),
                Text.truncate(item.getLabel(), 80),
                item.getChannel(),
                Text.truncate(item.getCategory(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getEndsAt()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralScoreView> toCollateralScoreViews(List<CollateralScore> items) {
        List<CollateralScoreView> views = new ArrayList<>();
        for (CollateralScore item : items) {
            views.add(toCollateralScoreView(item));
        }
        return views;
    }

    public static double sumCollateralScoreView(CollateralScoreView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedValueDate + parsedFloorValue + (double) parsedEndsAt;
    }
}
