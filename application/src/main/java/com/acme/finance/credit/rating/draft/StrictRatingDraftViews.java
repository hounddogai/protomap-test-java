package com.acme.finance.credit.rating.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictRatingDraftViews {
    private StrictRatingDraftViews() {}

    public static StrictRatingDraftView toStrictRatingDraftView(StrictRatingDraft item) {
        return new StrictRatingDraftView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getValueDate()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getName(), 64),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isVisible()),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictRatingDraftView> toStrictRatingDraftViews(List<StrictRatingDraft> items) {
        List<StrictRatingDraftView> views = new ArrayList<>();
        for (StrictRatingDraft item : items) {
            views.add(toStrictRatingDraftView(item));
        }
        return views;
    }

    public static double sumStrictRatingDraftView(StrictRatingDraftView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedCost = Double.parseDouble(view.costText());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedValueDate + parsedCost + parsedAmount;
    }
}
