package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.text.Text;

/** A provision quota. Its code is unique within a tenant. */
public final class ProvisionQuota {
    private String code;
    private final String label;
    private String timezone;
    private final double threshold;
    private String notes;
    private final double rate;
    private int quantity;
    private final double score;
    private final boolean archived;
    private ProvisionQuotaStatus status;

    public ProvisionQuota(
            String code,
            String label,
            String timezone,
            double threshold,
            String notes,
            double rate,
            int quantity,
            double score,
            boolean archived,
            ProvisionQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.threshold = threshold;
        this.notes = notes;
        this.rate = rate;
        this.quantity = quantity;
        this.score = score;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getRate() {
        return rate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getScore() {
        return score;
    }

    public boolean isArchived() {
        return archived;
    }

    public ProvisionQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ProvisionQuotaStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == ProvisionQuotaStatus.COMPLETED || next == ProvisionQuotaStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ProvisionQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedLoad() {
        return Math.round(((double) quantity + score) * 100.0) / 100.0;
    }

    public ProvisionQuota copy() {
        return new ProvisionQuota(code, label, timezone, threshold, notes, rate, quantity, score, archived, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
