package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultCapitalCallSlotViews {
    private DefaultCapitalCallSlotViews() {}

    public static DefaultCapitalCallSlotView toDefaultCapitalCallSlotView(DefaultCapitalCallSlot item) {
        return new DefaultCapitalCallSlotView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getGlAccount(),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultCapitalCallSlotView> toDefaultCapitalCallSlotViews(List<DefaultCapitalCallSlot> items) {
        List<DefaultCapitalCallSlotView> views = new ArrayList<>();
        for (DefaultCapitalCallSlot item : items) {
            views.add(toDefaultCapitalCallSlotView(item));
        }
        return views;
    }

    public static double sumDefaultCapitalCallSlotView(DefaultCapitalCallSlotView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedRevision + (double) parsedUpdatedAt;
    }
}
