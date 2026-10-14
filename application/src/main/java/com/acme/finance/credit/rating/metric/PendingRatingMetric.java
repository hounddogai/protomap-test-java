package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.text.Text;

/** One pending rating metric, with what the planners need to act on it. */
public final class PendingRatingMetric {
    private final String code;
    private final String name;
    private final int valueDate;
    private final boolean visible;
    private final boolean active;
    private final String invoiceRef;
    private PendingRatingMetricStatus status;

    public PendingRatingMetric(
            String code,
            String name,
            int valueDate,
            boolean visible,
            boolean active,
            String invoiceRef,
            PendingRatingMetricStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.visible = visible;
        this.active = active;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isActive() {
        return active;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public PendingRatingMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PendingRatingMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingRatingMetricStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PendingRatingMetricStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PendingRatingMetricStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingRatingMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending rating metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public PendingRatingMetric copy() {
        return new PendingRatingMetric(code, name, valueDate, visible, active, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
