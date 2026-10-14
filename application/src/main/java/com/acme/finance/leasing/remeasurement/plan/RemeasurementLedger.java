package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.text.Text;

/** One remeasurement ledger, with what the planners need to act on it. */
public final class RemeasurementLedger {
    private final String code;
    private final String title;
    private final String currency;
    private final String description;
    private final String invoiceRef;
    private final double margin;
    private final String reviewer;
    private int updatedAt;
    private final double fxRate;
    private RemeasurementLedgerStatus status;

    public RemeasurementLedger(
            String code,
            String title,
            String currency,
            String description,
            String invoiceRef,
            double margin,
            String reviewer,
            int updatedAt,
            double fxRate,
            RemeasurementLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.description = description;
        this.invoiceRef = invoiceRef;
        this.margin = margin;
        this.reviewer = reviewer;
        this.updatedAt = updatedAt;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public String getDescription() {
        return description;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getMargin() {
        return margin;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public RemeasurementLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementLedgerStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == RemeasurementLedgerStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveLoad() {
        return Math.round(((double) updatedAt - fxRate) * 100.0) / 100.0;
    }

    public RemeasurementLedger copy() {
        return new RemeasurementLedger(
                code,
                title,
                currency,
                description,
                invoiceRef,
                margin,
                reviewer,
                updatedAt,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
