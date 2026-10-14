package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.text.Text;

/** A batched withholding estimate. Its code is unique within a tenant. */
public final class BatchedWithholdingEstimate {
    private String code;
    private final String label;
    private String checksum;
    private final double threshold;
    private int capacity;
    private double exposure;
    private int updatedAt;
    private final double interestRate;
    private final double ceiling;
    private final int durationMinutes;
    private BatchedWithholdingEstimateStatus status;

    public BatchedWithholdingEstimate(
            String code,
            String label,
            String checksum,
            double threshold,
            int capacity,
            double exposure,
            int updatedAt,
            double interestRate,
            double ceiling,
            int durationMinutes,
            BatchedWithholdingEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.threshold = threshold;
        this.capacity = capacity;
        this.exposure = exposure;
        this.updatedAt = updatedAt;
        this.interestRate = interestRate;
        this.ceiling = ceiling;
        this.durationMinutes = durationMinutes;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public BatchedWithholdingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedWithholdingEstimateStatus status) {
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

    public boolean canMoveTo(BatchedWithholdingEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == BatchedWithholdingEstimateStatus.SUSPENDED;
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedWithholdingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched withholding estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "batched withholding estimate", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) updatedAt + (double) durationMinutes) * 100.0) / 100.0;
    }

    public BatchedWithholdingEstimate copy() {
        return new BatchedWithholdingEstimate(
                code,
                label,
                checksum,
                threshold,
                capacity,
                exposure,
                updatedAt,
                interestRate,
                ceiling,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
