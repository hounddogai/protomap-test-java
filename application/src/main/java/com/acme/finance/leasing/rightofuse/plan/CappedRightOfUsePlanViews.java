package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRightOfUsePlanViews {
    private CappedRightOfUsePlanViews() {}

    public static CappedRightOfUsePlanView toCappedRightOfUsePlanView(CappedRightOfUsePlan item) {
        return new CappedRightOfUsePlanView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isActive()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedRightOfUsePlanView> toCappedRightOfUsePlanViews(List<CappedRightOfUsePlan> items) {
        List<CappedRightOfUsePlanView> views = new ArrayList<>();
        for (CappedRightOfUsePlan item : items) {
            views.add(toCappedRightOfUsePlanView(item));
        }
        return views;
    }

    public static double sumCappedRightOfUsePlanView(CappedRightOfUsePlanView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedQuantity + parsedDiscount + parsedRate;
    }
}
