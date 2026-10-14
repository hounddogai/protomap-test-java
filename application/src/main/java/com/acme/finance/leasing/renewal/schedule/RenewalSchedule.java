package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a renewal schedule and its current status. */
public final class RenewalSchedule {
    private final String code;
    private final String label;
    private String invoiceRef;
    private final double weight;
    private String summary;
    private final String currency;
    private final int durationMinutes;
    private final String channel;
    private final double score;
    private RenewalScheduleStatus status;

    public RenewalSchedule(
            String code,
            String label,
            String invoiceRef,
            double weight,
            String summary,
            String currency,
            int durationMinutes,
            String channel,
            double score,
            RenewalScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.weight = weight;
        this.summary = summary;
        this.currency = currency;
        this.durationMinutes = durationMinutes;
        this.channel = channel;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getWeight() {
        return weight;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getCurrency() {
        return currency;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getChannel() {
        return channel;
    }

    public double getScore() {
        return score;
    }

    public RenewalScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RenewalScheduleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == RenewalScheduleStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "renewal schedule", code);
    }

    public double adjustedValue() {
        return Math.round((double) durationMinutes * score * 100.0) / 100.0;
    }

    public RenewalSchedule copy() {
        return new RenewalSchedule(
                code,
                label,
                invoiceRef,
                weight,
                summary,
                currency,
                durationMinutes,
                channel,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
