package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCreditLineSlotViews {
    private RegionalCreditLineSlotViews() {}

    public static RegionalCreditLineSlotView toRegionalCreditLineSlotView(RegionalCreditLineSlot item) {
        return new RegionalCreditLineSlotView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getPriority()),
                item.getContactEmail(),
                Text.truncate(item.getFiscalPeriod(), 120),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalCreditLineSlotView> toRegionalCreditLineSlotViews(List<RegionalCreditLineSlot> items) {
        List<RegionalCreditLineSlotView> views = new ArrayList<>();
        for (RegionalCreditLineSlot item : items) {
            views.add(toRegionalCreditLineSlotView(item));
        }
        return views;
    }

    public static double sumRegionalCreditLineSlotView(RegionalCreditLineSlotView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return parsedPrincipal + (double) parsedPriority + (double) parsedValueDate;
    }
}
