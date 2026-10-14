package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.text.Text;

/** A default nexus threshold as the nexus team keeps it. */
public final class DefaultNexusThreshold {
    private final String code;
    private final String label;
    private double amount;
    private String counterparty;
    private double exposure;
    private int startsAt;
    private final int tenorDays;
    private String title;
    private DefaultNexusThresholdStatus status;

    public DefaultNexusThreshold(
            String code,
            String label,
            double amount,
            String counterparty,
            double exposure,
            int startsAt,
            int tenorDays,
            String title,
            DefaultNexusThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.counterparty = counterparty;
        this.exposure = exposure;
        this.startsAt = startsAt;
        this.tenorDays = tenorDays;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public DefaultNexusThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultNexusThresholdStatus status) {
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

    public boolean canMoveTo(DefaultNexusThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DefaultNexusThresholdStatus.IN_PROGRESS || next == DefaultNexusThresholdStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DefaultNexusThresholdStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == DefaultNexusThresholdStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DefaultNexusThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default nexus threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedTotal() {
        return Math.round((amount + (double) startsAt) * 100.0) / 100.0;
    }

    public DefaultNexusThreshold copy() {
        return new DefaultNexusThreshold(
                code,
                label,
                amount,
                counterparty,
                exposure,
                startsAt,
                tenorDays,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
