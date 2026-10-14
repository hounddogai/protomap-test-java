package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.text.Text;

/** A fallback collateral threshold as the collateral team keeps it. */
public final class FallbackCollateralThreshold {
    private final String code;
    private String label;
    private String timezone;
    private final int retries;
    private final double maximum;
    private int revision;
    private double amount;
    private FallbackCollateralThresholdStatus status;

    public FallbackCollateralThreshold(
            String code,
            String label,
            String timezone,
            int retries,
            double maximum,
            int revision,
            double amount,
            FallbackCollateralThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.retries = retries;
        this.maximum = maximum;
        this.revision = revision;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getRetries() {
        return retries;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public FallbackCollateralThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCollateralThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackCollateralThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == FallbackCollateralThresholdStatus.DRAINING || next == FallbackCollateralThresholdStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackCollateralThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback collateral threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round((maximum + amount) * 100.0) / 100.0;
    }

    public FallbackCollateralThreshold copy() {
        return new FallbackCollateralThreshold(code, label, timezone, retries, maximum, revision, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
