package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;

/** A batched exposure bundle as the exposure team keeps it. */
public final class BatchedExposureBundle {
    private String code;
    private final String name;
    private final String timezone;
    private final boolean pinned;
    private String description;
    private final double score;
    private BatchedExposureBundleStatus status;

    public BatchedExposureBundle(
            String code,
            String name,
            String timezone,
            boolean pinned,
            String description,
            double score,
            BatchedExposureBundleStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.pinned = pinned;
        this.description = description;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getScore() {
        return score;
    }

    public BatchedExposureBundleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedExposureBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedExposureBundleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BatchedExposureBundleStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == BatchedExposureBundleStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == BatchedExposureBundleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedExposureBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched exposure bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return score;
    }

    public BatchedExposureBundle copy() {
        return new BatchedExposureBundle(code, name, timezone, pinned, description, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
