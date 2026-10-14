package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A batched period close bundle. Its code is unique within a tenant. */
public final class BatchedPeriodCloseBundle {
    private final String code;
    private String label;
    private double maximum;
    private final List<String> tags;
    private String costCenter;
    private final double floorValue;
    private final int capacity;
    private BatchedPeriodCloseBundleStatus status;

    public BatchedPeriodCloseBundle(
            String code,
            String label,
            double maximum,
            List<String> tags,
            String costCenter,
            double floorValue,
            int capacity,
            BatchedPeriodCloseBundleStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.tags = tags;
        this.costCenter = costCenter;
        this.floorValue = floorValue;
        this.capacity = capacity;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getCapacity() {
        return capacity;
    }

    public BatchedPeriodCloseBundleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPeriodCloseBundleStatus status) {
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

    public boolean canMoveTo(BatchedPeriodCloseBundleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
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
                return next == BatchedPeriodCloseBundleStatus.DRAINING;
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

    public void moveTo(BatchedPeriodCloseBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched period close bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched period close bundle", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netVolume() {
        return Math.round((double) capacity * maximum * 100.0) / 100.0;
    }

    public BatchedPeriodCloseBundle copy() {
        return new BatchedPeriodCloseBundle(code, label, maximum, tags, costCenter, floorValue, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
