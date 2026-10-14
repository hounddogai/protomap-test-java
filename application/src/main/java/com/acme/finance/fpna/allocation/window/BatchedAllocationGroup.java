package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.text.Text;

/** A batched allocation group. Its code is unique within a tenant. */
public final class BatchedAllocationGroup {
    private String code;
    private String label;
    private double ratio;
    private String ownerId;
    private double maximum;
    private BatchedAllocationGroupStatus status;

    public BatchedAllocationGroup(
            String code,
            String label,
            double ratio,
            String ownerId,
            double maximum,
            BatchedAllocationGroupStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.ownerId = ownerId;
        this.maximum = maximum;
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

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public BatchedAllocationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedAllocationGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedAllocationGroupStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedAllocationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched allocation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched allocation group", code);
    }

    public double projectedTotal() {
        return Math.round((maximum - ratio) * 100.0) / 100.0;
    }

    public BatchedAllocationGroup copy() {
        return new BatchedAllocationGroup(code, label, ratio, ownerId, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
