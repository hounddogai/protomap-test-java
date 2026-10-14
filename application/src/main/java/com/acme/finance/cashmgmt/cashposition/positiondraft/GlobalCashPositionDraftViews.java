package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalCashPositionDraftViews {
    private GlobalCashPositionDraftViews() {}

    public static GlobalCashPositionDraftView toGlobalCashPositionDraftView(GlobalCashPositionDraft item) {
        return new GlobalCashPositionDraftView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getDescription(),
                Integer.toString(item.getStartsAt()),
                item.getGlAccount(),
                Text.truncate(item.getSegment(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getEntityCode(), 120),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isPinned()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalCashPositionDraftView> toGlobalCashPositionDraftViews(List<GlobalCashPositionDraft> items) {
        List<GlobalCashPositionDraftView> views = new ArrayList<>();
        for (GlobalCashPositionDraft item : items) {
            views.add(toGlobalCashPositionDraftView(item));
        }
        return views;
    }

    public static double sumGlobalCashPositionDraftView(GlobalCashPositionDraftView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedStartsAt + parsedRatio + (double) parsedLimit;
    }
}
