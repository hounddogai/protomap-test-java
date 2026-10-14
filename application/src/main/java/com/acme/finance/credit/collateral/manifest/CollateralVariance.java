package com.acme.finance.credit.collateral.manifest;

import com.acme.finance.kit.text.Text;

/** One collateral variance, with what the planners need to act on it. */
public final class CollateralVariance {
    private String code;
    private String label;
    private double threshold;
    private final String reviewer;
    private double ceiling;
    private final int bookingDate;
    private int batchSize;
    private final double margin;
    private CollateralVarianceStatus status;

    public CollateralVariance(
            String code,
            String label,
            double threshold,
            String reviewer,
            double ceiling,
            int bookingDate,
            int batchSize,
            double margin,
            CollateralVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.reviewer = reviewer;
        this.ceiling = ceiling;
        this.bookingDate = bookingDate;
        this.batchSize = batchSize;
        this.margin = margin;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getMargin() {
        return margin;
    }

    public CollateralVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralVarianceStatus next) {
        switch (status) {
            case NEW -> {
                return next == CollateralVarianceStatus.RUNNING;
            }
            case QUEUED -> {
                return next == CollateralVarianceStatus.DONE || next == CollateralVarianceStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == CollateralVarianceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CollateralVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "collateral variance", code);
    }

    public double weightedExposure() {
        return Math.round((double) batchSize * threshold * 100.0) / 100.0;
    }

    public CollateralVariance copy() {
        return new CollateralVariance(
                code,
                label,
                threshold,
                reviewer,
                ceiling,
                bookingDate,
                batchSize,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
