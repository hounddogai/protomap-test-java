package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.text.Text;

/** One batched withholding threshold, with what the planners need to act on it. */
public final class BatchedWithholdingThreshold {
    private final String code;
    private String title;
    private final int attempts;
    private int graceDays;
    private final int batchSize;
    private String category;
    private final double interestRate;
    private BatchedWithholdingThresholdStatus status;

    public BatchedWithholdingThreshold(
            String code,
            String title,
            int attempts,
            int graceDays,
            int batchSize,
            String category,
            double interestRate,
            BatchedWithholdingThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.graceDays = graceDays;
        this.batchSize = batchSize;
        this.category = category;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public BatchedWithholdingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedWithholdingThresholdStatus status) {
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

    public boolean canMoveTo(BatchedWithholdingThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BatchedWithholdingThresholdStatus.PENDING || next == BatchedWithholdingThresholdStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == BatchedWithholdingThresholdStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BatchedWithholdingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched withholding threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) batchSize + interestRate) * 100.0) / 100.0;
    }

    public BatchedWithholdingThreshold copy() {
        return new BatchedWithholdingThreshold(
                code,
                title,
                attempts,
                graceDays,
                batchSize,
                category,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
