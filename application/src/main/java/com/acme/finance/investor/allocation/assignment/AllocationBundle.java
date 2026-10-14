package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.text.Text;

/** A allocation bundle. Its code is unique within a tenant. */
public final class AllocationBundle {
    private final String code;
    private final String name;
    private final String description;
    private final String costCenter;
    private final boolean visible;
    private final double score;
    private AllocationBundleStatus status;

    public AllocationBundle(
            String code,
            String name,
            String description,
            String costCenter,
            boolean visible,
            double score,
            AllocationBundleStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.costCenter = costCenter;
        this.visible = visible;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getScore() {
        return score;
    }

    public AllocationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationBundleStatus status) {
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

    public boolean canMoveTo(AllocationBundleStatus next) {
        switch (status) {
            case NEW -> {
                return next == AllocationBundleStatus.RUNNING || next == AllocationBundleStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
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

    public void moveTo(AllocationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return score;
    }

    public AllocationBundle copy() {
        return new AllocationBundle(code, name, description, costCenter, visible, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
