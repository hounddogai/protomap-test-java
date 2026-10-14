package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseSegmentViews {
    private RightOfUseSegmentViews() {}

    public static RightOfUseSegmentView toRightOfUseSegmentView(RightOfUseSegment item) {
        return new RightOfUseSegmentView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getEntityCode(), 64),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseSegmentView> toRightOfUseSegmentViews(List<RightOfUseSegment> items) {
        List<RightOfUseSegmentView> views = new ArrayList<>();
        for (RightOfUseSegment item : items) {
            views.add(toRightOfUseSegmentView(item));
        }
        return views;
    }

    public static double sumRightOfUseSegmentView(RightOfUseSegmentView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedPriority + (double) parsedTenorDays + parsedWeight;
    }
}
