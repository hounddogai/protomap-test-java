package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultStatutoryReturnSegmentViews {
    private DefaultStatutoryReturnSegmentViews() {}

    public static DefaultStatutoryReturnSegmentView toDefaultStatutoryReturnSegmentView(DefaultStatutoryReturnSegment item) {
        return new DefaultStatutoryReturnSegmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getCounterparty(), 80),
                item.getExternalRef(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isActive()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultStatutoryReturnSegmentView> toDefaultStatutoryReturnSegmentViews(List<DefaultStatutoryReturnSegment> items) {
        List<DefaultStatutoryReturnSegmentView> views = new ArrayList<>();
        for (DefaultStatutoryReturnSegment item : items) {
            views.add(toDefaultStatutoryReturnSegmentView(item));
        }
        return views;
    }

    public static double sumDefaultStatutoryReturnSegmentView(DefaultStatutoryReturnSegmentView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedDiscount + parsedCost;
    }
}
