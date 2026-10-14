package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.text.Text;

/** A scheduled commitment metric as the commitment team keeps it. */
public final class ScheduledCommitmentMetric {
    private String code;
    private final String title;
    private String summary;
    private String notes;
    private final String externalRef;
    private final boolean active;
    private final int quantity;
    private final String entityCode;
    private ScheduledCommitmentMetricStatus status;

    public ScheduledCommitmentMetric(
            String code,
            String title,
            String summary,
            String notes,
            String externalRef,
            boolean active,
            int quantity,
            String entityCode,
            ScheduledCommitmentMetricStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.notes = notes;
        this.externalRef = externalRef;
        this.active = active;
        this.quantity = quantity;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isActive() {
        return active;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public ScheduledCommitmentMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCommitmentMetricStatus status) {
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

    public boolean canMoveTo(ScheduledCommitmentMetricStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledCommitmentMetricStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduledCommitmentMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled commitment metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public ScheduledCommitmentMetric copy() {
        return new ScheduledCommitmentMetric(
                code,
                title,
                summary,
                notes,
                externalRef,
                active,
                quantity,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
