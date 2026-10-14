package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientContractVarianceViews {
    private LenientContractVarianceViews() {}

    public static LenientContractVarianceView toLenientContractVarianceView(LenientContractVariance item) {
        return new LenientContractVarianceView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isPinned()),
                item.getFiscalPeriod(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientContractVarianceView> toLenientContractVarianceViews(List<LenientContractVariance> items) {
        List<LenientContractVarianceView> views = new ArrayList<>();
        for (LenientContractVariance item : items) {
            views.add(toLenientContractVarianceView(item));
        }
        return views;
    }

    public static double sumLenientContractVarianceView(LenientContractVarianceView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedApprovalLimit + parsedMaximum + (double) parsedVersion;
    }
}
