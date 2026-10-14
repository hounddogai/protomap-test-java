package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.text.Text;

/** A regional journal ledger as the journal team keeps it. */
public final class RegionalJournalLedger {
    private final String code;
    private String title;
    private final String description;
    private String region;
    private final String ownerId;
    private final int limit;
    private final double minimum;
    private final int quantity;
    private final String summary;
    private final String invoiceRef;
    private final double margin;
    private RegionalJournalLedgerStatus status;

    public RegionalJournalLedger(
            String code,
            String title,
            String description,
            String region,
            String ownerId,
            int limit,
            double minimum,
            int quantity,
            String summary,
            String invoiceRef,
            double margin,
            RegionalJournalLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.region = region;
        this.ownerId = ownerId;
        this.limit = limit;
        this.minimum = minimum;
        this.quantity = quantity;
        this.summary = summary;
        this.invoiceRef = invoiceRef;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getLimit() {
        return limit;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSummary() {
        return summary;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getMargin() {
        return margin;
    }

    public RegionalJournalLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalJournalLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalJournalLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RegionalJournalLedgerStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalJournalLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional journal ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional journal ledger", code);
    }

    public double weightedValue() {
        return Math.round((minimum - margin) * 100.0) / 100.0;
    }

    public RegionalJournalLedger copy() {
        return new RegionalJournalLedger(
                code,
                title,
                description,
                region,
                ownerId,
                limit,
                minimum,
                quantity,
                summary,
                invoiceRef,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
