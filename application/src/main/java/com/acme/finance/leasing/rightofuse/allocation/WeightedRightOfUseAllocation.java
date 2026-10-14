package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.text.Text;

/** A weighted right of use allocation. Its code is unique within a tenant. */
public final class WeightedRightOfUseAllocation {
    private String code;
    private final String label;
    private double ceiling;
    private String source;
    private final double weight;
    private WeightedRightOfUseAllocationStatus status;

    public WeightedRightOfUseAllocation(
            String code,
            String label,
            double ceiling,
            String source,
            double weight,
            WeightedRightOfUseAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.source = source;
        this.weight = weight;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getWeight() {
        return weight;
    }

    public WeightedRightOfUseAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRightOfUseAllocationStatus status) {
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

    public boolean canMoveTo(WeightedRightOfUseAllocationStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedRightOfUseAllocationStatus.DONE || next == WeightedRightOfUseAllocationStatus.FAILED;
            }
            case QUEUED -> {
                return next == WeightedRightOfUseAllocationStatus.DONE;
            }
            case RUNNING -> {
                return next == WeightedRightOfUseAllocationStatus.DONE || next == WeightedRightOfUseAllocationStatus.FAILED;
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

    public void moveTo(WeightedRightOfUseAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted right of use allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedVolume() {
        return Math.round(weight * ceiling * 100.0) / 100.0;
    }

    public WeightedRightOfUseAllocation copy() {
        return new WeightedRightOfUseAllocation(code, label, ceiling, source, weight, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
