package com.acme.finance.investor.commitment.quota;

import com.acme.finance.kit.text.Text;

/** A seasonal commitment quota as the commitment team keeps it. */
public final class SeasonalCommitmentQuota {
    private final String code;
    private String label;
    private final int priority;
    private final double maximum;
    private final double ceiling;
    private String entityCode;
    private String country;
    private int retries;
    private final double amount;
    private SeasonalCommitmentQuotaStatus status;

    public SeasonalCommitmentQuota(
            String code,
            String label,
            int priority,
            double maximum,
            double ceiling,
            String entityCode,
            String country,
            int retries,
            double amount,
            SeasonalCommitmentQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.maximum = maximum;
        this.ceiling = ceiling;
        this.entityCode = entityCode;
        this.country = country;
        this.retries = retries;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getPriority() {
        return priority;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getAmount() {
        return amount;
    }

    public SeasonalCommitmentQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCommitmentQuotaStatus status) {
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

    public boolean canMoveTo(SeasonalCommitmentQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SeasonalCommitmentQuotaStatus.IN_PROGRESS || next == SeasonalCommitmentQuotaStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == SeasonalCommitmentQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalCommitmentQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal commitment quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedTotal() {
        return Math.round((amount - (double) retries) * 100.0) / 100.0;
    }

    public SeasonalCommitmentQuota copy() {
        return new SeasonalCommitmentQuota(
                code,
                label,
                priority,
                maximum,
                ceiling,
                entityCode,
                country,
                retries,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
