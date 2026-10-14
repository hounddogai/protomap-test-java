package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryLimitBreachSegmentViews {
    private PrimaryLimitBreachSegmentViews() {}

    public static PrimaryLimitBreachSegmentView toPrimaryLimitBreachSegmentView(PrimaryLimitBreachSegment item) {
        return new PrimaryLimitBreachSegmentView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getFiscalPeriod(), 80),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryLimitBreachSegmentView> toPrimaryLimitBreachSegmentViews(List<PrimaryLimitBreachSegment> items) {
        List<PrimaryLimitBreachSegmentView> views = new ArrayList<>();
        for (PrimaryLimitBreachSegment item : items) {
            views.add(toPrimaryLimitBreachSegmentView(item));
        }
        return views;
    }

    public static double sumPrimaryLimitBreachSegmentView(PrimaryLimitBreachSegmentView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedCreatedAt + (double) parsedSequence;
    }
}
