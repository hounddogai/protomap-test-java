package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.text.Text;

/** A distribution estimate. Its code is unique within a tenant. */
public final class DistributionEstimate {
    private final String code;
    private final String label;
    private int batchSize;
    private final boolean active;
    private double score;
    private final double threshold;
    private DistributionEstimateStatus status;

    public DistributionEstimate(
            String code,
            String label,
            int batchSize,
            boolean active,
            double score,
            double threshold,
            DistributionEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.active = active;
        this.score = score;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public boolean isActive() {
        return active;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getThreshold() {
        return threshold;
    }

    public DistributionEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionEstimateStatus status) {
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

    public boolean canMoveTo(DistributionEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DistributionEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedExposure() {
        return Math.round((score - threshold) * 100.0) / 100.0;
    }

    public DistributionEstimate copy() {
        return new DistributionEstimate(code, label, batchSize, active, score, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
