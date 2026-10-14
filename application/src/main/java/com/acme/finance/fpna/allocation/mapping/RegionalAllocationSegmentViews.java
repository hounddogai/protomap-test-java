package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAllocationSegmentViews {
    private RegionalAllocationSegmentViews() {}

    public static RegionalAllocationSegmentView toRegionalAllocationSegmentView(RegionalAllocationSegment item) {
        return new RegionalAllocationSegmentView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getName(), 80),
                item.getCurrency(),
                item.getLedgerCode(),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAllocationSegmentView> toRegionalAllocationSegmentViews(List<RegionalAllocationSegment> items) {
        List<RegionalAllocationSegmentView> views = new ArrayList<>();
        for (RegionalAllocationSegment item : items) {
            views.add(toRegionalAllocationSegmentView(item));
        }
        return views;
    }

    public static double sumRegionalAllocationSegmentView(RegionalAllocationSegmentView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
