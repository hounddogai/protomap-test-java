package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedCashPositionDraftViews {
    private WeightedCashPositionDraftViews() {}

    public static WeightedCashPositionDraftView toWeightedCashPositionDraftView(WeightedCashPositionDraft item) {
        return new WeightedCashPositionDraftView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getGraceDays()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getContactEmail(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedCashPositionDraftView> toWeightedCashPositionDraftViews(List<WeightedCashPositionDraft> items) {
        List<WeightedCashPositionDraftView> views = new ArrayList<>();
        for (WeightedCashPositionDraft item : items) {
            views.add(toWeightedCashPositionDraftView(item));
        }
        return views;
    }

    public static double sumWeightedCashPositionDraftView(WeightedCashPositionDraftView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedSequence + (double) parsedStartsAt + (double) parsedGraceDays;
    }
}
