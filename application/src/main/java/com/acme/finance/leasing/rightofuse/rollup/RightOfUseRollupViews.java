package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseRollupViews {
    private RightOfUseRollupViews() {}

    public static RightOfUseRollupView toRightOfUseRollupView(RightOfUseRollup item) {
        return new RightOfUseRollupView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 120),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getRevision()),
                item.getSource(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getNotes(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseRollupView> toRightOfUseRollupViews(List<RightOfUseRollup> items) {
        List<RightOfUseRollupView> views = new ArrayList<>();
        for (RightOfUseRollup item : items) {
            views.add(toRightOfUseRollupView(item));
        }
        return views;
    }

    public static double sumRightOfUseRollupView(RightOfUseRollupView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedMargin + (double) parsedBatchSize + (double) parsedRevision;
    }
}
