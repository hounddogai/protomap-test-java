package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredApprovalChainEstimateViews {
    private TieredApprovalChainEstimateViews() {}

    public static TieredApprovalChainEstimateView toTieredApprovalChainEstimateView(TieredApprovalChainEstimate item) {
        return new TieredApprovalChainEstimateView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getPhone(),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredApprovalChainEstimateView> toTieredApprovalChainEstimateViews(List<TieredApprovalChainEstimate> items) {
        List<TieredApprovalChainEstimateView> views = new ArrayList<>();
        for (TieredApprovalChainEstimate item : items) {
            views.add(toTieredApprovalChainEstimateView(item));
        }
        return views;
    }

    public static double sumTieredApprovalChainEstimateView(TieredApprovalChainEstimateView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedStartsAt + parsedRate;
    }
}
