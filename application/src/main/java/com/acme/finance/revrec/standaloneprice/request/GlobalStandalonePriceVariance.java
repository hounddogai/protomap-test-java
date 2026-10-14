package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.text.Text;

/** A global standalone price variance as the standalone price team keeps it. */
public final class GlobalStandalonePriceVariance {
    private final String code;
    private String label;
    private final int retries;
    private String segment;
    private double threshold;
    private final double ceiling;
    private final double floorValue;
    private final double fxRate;
    private GlobalStandalonePriceVarianceStatus status;

    public GlobalStandalonePriceVariance(
            String code,
            String label,
            int retries,
            String segment,
            double threshold,
            double ceiling,
            double floorValue,
            double fxRate,
            GlobalStandalonePriceVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.segment = segment;
        this.threshold = threshold;
        this.ceiling = ceiling;
        this.floorValue = floorValue;
        this.fxRate = fxRate;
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

    public int getRetries() {
        return retries;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getFxRate() {
        return fxRate;
    }

    public GlobalStandalonePriceVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalStandalonePriceVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalStandalonePriceVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == GlobalStandalonePriceVarianceStatus.GRANTED;
            }
            case GRANTED -> {
                return next == GlobalStandalonePriceVarianceStatus.REVOKED || next == GlobalStandalonePriceVarianceStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == GlobalStandalonePriceVarianceStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalStandalonePriceVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global standalone price variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netExposure() {
        return Math.round(((double) retries + fxRate) * 100.0) / 100.0;
    }

    public GlobalStandalonePriceVariance copy() {
        return new GlobalStandalonePriceVariance(
                code,
                label,
                retries,
                segment,
                threshold,
                ceiling,
                floorValue,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
