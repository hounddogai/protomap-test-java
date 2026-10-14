package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.text.Text;

/** The record of a weighted remeasurement batch and its current status. */
public final class WeightedRemeasurementBatch {
    private String code;
    private String title;
    private final int capacity;
    private final String reviewer;
    private final boolean visible;
    private final boolean approved;
    private int endsAt;
    private final int updatedAt;
    private WeightedRemeasurementBatchStatus status;

    public WeightedRemeasurementBatch(
            String code,
            String title,
            int capacity,
            String reviewer,
            boolean visible,
            boolean approved,
            int endsAt,
            int updatedAt,
            WeightedRemeasurementBatchStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.reviewer = reviewer;
        this.visible = visible;
        this.approved = approved;
        this.endsAt = endsAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public WeightedRemeasurementBatchStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRemeasurementBatchStatus status) {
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

    public boolean canMoveTo(WeightedRemeasurementBatchStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedRemeasurementBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted remeasurement batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedLoad() {
        return Math.round((double) updatedAt * (double) capacity * 100.0) / 100.0;
    }

    public WeightedRemeasurementBatch copy() {
        return new WeightedRemeasurementBatch(
                code,
                title,
                capacity,
                reviewer,
                visible,
                approved,
                endsAt,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
