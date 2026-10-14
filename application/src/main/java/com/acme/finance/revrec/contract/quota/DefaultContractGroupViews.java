package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultContractGroupViews {
    private DefaultContractGroupViews() {}

    public static DefaultContractGroupView toDefaultContractGroupView(DefaultContractGroup item) {
        return new DefaultContractGroupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getSummary(),
                Text.truncate(item.getExternalRef(), 120),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getChecksum(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultContractGroupView> toDefaultContractGroupViews(List<DefaultContractGroup> items) {
        List<DefaultContractGroupView> views = new ArrayList<>();
        for (DefaultContractGroup item : items) {
            views.add(toDefaultContractGroupView(item));
        }
        return views;
    }

    public static double sumDefaultContractGroupView(DefaultContractGroupView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedEndsAt + parsedRatio;
    }
}
