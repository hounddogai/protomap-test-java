package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.text.Text;

/** A withholding threshold. Its code is unique within a tenant. */
public final class WithholdingThreshold {
    private String code;
    private final String label;
    private String counterparty;
    private final boolean archived;
    private double exposure;
    private final double weight;
    private final double margin;
    private int startsAt;
    private WithholdingThresholdStatus status;

    public WithholdingThreshold(
            String code,
            String label,
            String counterparty,
            boolean archived,
            double exposure,
            double weight,
            double margin,
            int startsAt,
            WithholdingThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.archived = archived;
        this.exposure = exposure;
        this.weight = weight;
        this.margin = margin;
        this.startsAt = startsAt;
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

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getWeight() {
        return weight;
    }

    public double getMargin() {
        return margin;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public WithholdingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingThresholdStatus status) {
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

    public boolean canMoveTo(WithholdingThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WithholdingThresholdStatus.SCHEDULED || next == WithholdingThresholdStatus.COMPLETED;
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
                return next == WithholdingThresholdStatus.COMPLETED || next == WithholdingThresholdStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round(((double) startsAt - weight) * 100.0) / 100.0;
    }

    public WithholdingThreshold copy() {
        return new WithholdingThreshold(
                code,
                label,
                counterparty,
                archived,
                exposure,
                weight,
                margin,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
