package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.text.Text;

/** The record of a weighted accrual snapshot and its current status. */
public final class WeightedAccrualSnapshot {
    private final String code;
    private final String label;
    private final double ratio;
    private final String channel;
    private final double rate;
    private final double fxRate;
    private final double score;
    private final String currency;
    private final String contactEmail;
    private final String counterparty;
    private WeightedAccrualSnapshotStatus status;

    public WeightedAccrualSnapshot(
            String code,
            String label,
            double ratio,
            String channel,
            double rate,
            double fxRate,
            double score,
            String currency,
            String contactEmail,
            String counterparty,
            WeightedAccrualSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.channel = channel;
        this.rate = rate;
        this.fxRate = fxRate;
        this.score = score;
        this.currency = currency;
        this.contactEmail = contactEmail;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRatio() {
        return ratio;
    }

    public String getChannel() {
        return channel;
    }

    public double getRate() {
        return rate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getScore() {
        return score;
    }

    public String getCurrency() {
        return currency;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public WeightedAccrualSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAccrualSnapshotStatus status) {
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

    public boolean canMoveTo(WeightedAccrualSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WeightedAccrualSnapshotStatus.COMPLETED || next == WeightedAccrualSnapshotStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == WeightedAccrualSnapshotStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == WeightedAccrualSnapshotStatus.COMPLETED || next == WeightedAccrualSnapshotStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == WeightedAccrualSnapshotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WeightedAccrualSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted accrual snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted accrual snapshot", code);
    }

    public double adjustedValue() {
        return Math.round((fxRate - ratio) * 100.0) / 100.0;
    }

    public WeightedAccrualSnapshot copy() {
        return new WeightedAccrualSnapshot(
                code,
                label,
                ratio,
                channel,
                rate,
                fxRate,
                score,
                currency,
                contactEmail,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
