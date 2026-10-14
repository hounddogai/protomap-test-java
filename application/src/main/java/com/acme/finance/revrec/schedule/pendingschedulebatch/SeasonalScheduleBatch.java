package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.text.Text;

/** A seasonal schedule batch. Its code is unique within a tenant. */
public final class SeasonalScheduleBatch {
    private final String code;
    private final String label;
    private final String reviewer;
    private final String invoiceRef;
    private final String title;
    private final double principal;
    private final String summary;
    private SeasonalScheduleBatchStatus status;

    public SeasonalScheduleBatch(
            String code,
            String label,
            String reviewer,
            String invoiceRef,
            String title,
            double principal,
            String summary,
            SeasonalScheduleBatchStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.invoiceRef = invoiceRef;
        this.title = title;
        this.principal = principal;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getSummary() {
        return summary;
    }

    public SeasonalScheduleBatchStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalScheduleBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalScheduleBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == SeasonalScheduleBatchStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalScheduleBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal schedule batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return principal;
    }

    public SeasonalScheduleBatch copy() {
        return new SeasonalScheduleBatch(code, label, reviewer, invoiceRef, title, principal, summary, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
