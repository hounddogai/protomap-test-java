package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.text.Text;

/** One rolling distribution variance, with what the planners need to act on it. */
public final class RollingDistributionVariance {
    private final String code;
    private final String label;
    private final String notes;
    private final String currency;
    private final String fiscalPeriod;
    private final String glAccount;
    private final double ratio;
    private final boolean pinned;
    private final double weight;
    private int revision;
    private RollingDistributionVarianceStatus status;

    public RollingDistributionVariance(
            String code,
            String label,
            String notes,
            String currency,
            String fiscalPeriod,
            String glAccount,
            double ratio,
            boolean pinned,
            double weight,
            int revision,
            RollingDistributionVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.currency = currency;
        this.fiscalPeriod = fiscalPeriod;
        this.glAccount = glAccount;
        this.ratio = ratio;
        this.pinned = pinned;
        this.weight = weight;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getNotes() {
        return notes;
    }

    public String getCurrency() {
        return currency;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getRatio() {
        return ratio;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getWeight() {
        return weight;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public RollingDistributionVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(RollingDistributionVarianceStatus status) {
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

    public boolean canMoveTo(RollingDistributionVarianceStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RollingDistributionVarianceStatus.ACTIVE || next == RollingDistributionVarianceStatus.CLOSED;
            }
            case PENDING -> {
                return next == RollingDistributionVarianceStatus.SUSPENDED;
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
                return next == RollingDistributionVarianceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RollingDistributionVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling distribution variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netValue() {
        return Math.round(((double) revision + ratio) * 100.0) / 100.0;
    }

    public RollingDistributionVariance copy() {
        return new RollingDistributionVariance(
                code,
                label,
                notes,
                currency,
                fiscalPeriod,
                glAccount,
                ratio,
                pinned,
                weight,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
