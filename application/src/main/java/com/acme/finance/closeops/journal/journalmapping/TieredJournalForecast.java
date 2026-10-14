package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.text.Text;

/** One tiered journal forecast, with what the planners need to act on it. */
public final class TieredJournalForecast {
    private final String code;
    private final String label;
    private final double minimum;
    private final double floorValue;
    private final String invoiceRef;
    private final String description;
    private final String ownerId;
    private final double principal;
    private final int sequence;
    private final int windowDays;
    private TieredJournalForecastStatus status;

    public TieredJournalForecast(
            String code,
            String label,
            double minimum,
            double floorValue,
            String invoiceRef,
            String description,
            String ownerId,
            double principal,
            int sequence,
            int windowDays,
            TieredJournalForecastStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.floorValue = floorValue;
        this.invoiceRef = invoiceRef;
        this.description = description;
        this.ownerId = ownerId;
        this.principal = principal;
        this.sequence = sequence;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getDescription() {
        return description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getSequence() {
        return sequence;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public TieredJournalForecastStatus getStatus() {
        return status;
    }

    public void setStatus(TieredJournalForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredJournalForecastStatus next) {
        switch (status) {
            case OPEN -> {
                return next == TieredJournalForecastStatus.IN_REVIEW || next == TieredJournalForecastStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == TieredJournalForecastStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredJournalForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered journal forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveTotal() {
        return Math.round(principal * floorValue * 100.0) / 100.0;
    }

    public TieredJournalForecast copy() {
        return new TieredJournalForecast(
                code,
                label,
                minimum,
                floorValue,
                invoiceRef,
                description,
                ownerId,
                principal,
                sequence,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
