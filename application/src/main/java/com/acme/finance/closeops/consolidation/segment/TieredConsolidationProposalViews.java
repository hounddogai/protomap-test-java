package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredConsolidationProposalViews {
    private TieredConsolidationProposalViews() {}

    public static TieredConsolidationProposalView toTieredConsolidationProposalView(TieredConsolidationProposal item) {
        return new TieredConsolidationProposalView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getChecksum(),
                item.getNotes(),
                item.getOwnerId(),
                Text.truncate(item.getInvoiceRef(), 120),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredConsolidationProposalView> toTieredConsolidationProposalViews(List<TieredConsolidationProposal> items) {
        List<TieredConsolidationProposalView> views = new ArrayList<>();
        for (TieredConsolidationProposal item : items) {
            views.add(toTieredConsolidationProposalView(item));
        }
        return views;
    }

    public static double sumTieredConsolidationProposalView(TieredConsolidationProposalView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedApprovalLimit + parsedRate + parsedThreshold;
    }
}
