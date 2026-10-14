package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalApprovalChainPreferenceViews {
    private GlobalApprovalChainPreferenceViews() {}

    public static GlobalApprovalChainPreferenceView toGlobalApprovalChainPreferenceView(GlobalApprovalChainPreference item) {
        return new GlobalApprovalChainPreferenceView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getCountry(),
                Text.truncate(item.getOwnerId(), 80),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalApprovalChainPreferenceView> toGlobalApprovalChainPreferenceViews(List<GlobalApprovalChainPreference> items) {
        List<GlobalApprovalChainPreferenceView> views = new ArrayList<>();
        for (GlobalApprovalChainPreference item : items) {
            views.add(toGlobalApprovalChainPreferenceView(item));
        }
        return views;
    }

    public static double sumGlobalApprovalChainPreferenceView(GlobalApprovalChainPreferenceView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedFxRate + (double) parsedBookingDate + parsedRate;
    }
}
