package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.text.Text;

/** One headcount plan group, with what the planners need to act on it. */
public final class HeadcountPlanGroup {
    private final String code;
    private final String label;
    private double exposure;
    private final String timezone;
    private final int capacity;
    private int version;
    private final double minimum;
    private final int batchSize;
    private String category;
    private HeadcountPlanGroupStatus status;

    public HeadcountPlanGroup(
            String code,
            String label,
            double exposure,
            String timezone,
            int capacity,
            int version,
            double minimum,
            int batchSize,
            String category,
            HeadcountPlanGroupStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.timezone = timezone;
        this.capacity = capacity;
        this.version = version;
        this.minimum = minimum;
        this.batchSize = batchSize;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMinimum() {
        return minimum;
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

    public HeadcountPlanGroupStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanGroupStatus status) {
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

    public boolean canMoveTo(HeadcountPlanGroupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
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

    public void moveTo(HeadcountPlanGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedTotal() {
        return Math.round(((double) batchSize - (double) capacity) * 100.0) / 100.0;
    }

    public HeadcountPlanGroup copy() {
        return new HeadcountPlanGroup(
                code,
                label,
                exposure,
                timezone,
                capacity,
                version,
                minimum,
                batchSize,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
