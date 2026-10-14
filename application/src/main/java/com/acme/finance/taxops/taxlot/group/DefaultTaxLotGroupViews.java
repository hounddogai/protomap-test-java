package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultTaxLotGroupViews {
    private DefaultTaxLotGroupViews() {}

    public static DefaultTaxLotGroupView toDefaultTaxLotGroupView(DefaultTaxLotGroup item) {
        return new DefaultTaxLotGroupView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getTimezone(), 64),
                Integer.toString(item.getPriority()),
                item.getCounterparty(),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultTaxLotGroupView> toDefaultTaxLotGroupViews(List<DefaultTaxLotGroup> items) {
        List<DefaultTaxLotGroupView> views = new ArrayList<>();
        for (DefaultTaxLotGroup item : items) {
            views.add(toDefaultTaxLotGroupView(item));
        }
        return views;
    }

    public static double sumDefaultTaxLotGroupView(DefaultTaxLotGroupView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedPriority + parsedPrincipal;
    }
}
