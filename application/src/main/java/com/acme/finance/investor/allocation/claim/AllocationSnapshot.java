package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.text.Text;

/** A allocation snapshot. Its code is unique within a tenant. */
public final class AllocationSnapshot {
    private String code;
    private final String label;
    private String costCenter;
    private final boolean archived;
    private final int graceDays;
    private final double fxRate;
    private final boolean active;
    private final double margin;
    private final double ceiling;
    private String notes;
    private final String name;
    private AllocationSnapshotStatus status;

    public AllocationSnapshot(
            String code,
            String label,
            String costCenter,
            boolean archived,
            int graceDays,
            double fxRate,
            boolean active,
            double margin,
            double ceiling,
            String notes,
            String name,
            AllocationSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.archived = archived;
        this.graceDays = graceDays;
        this.fxRate = fxRate;
        this.active = active;
        this.margin = margin;
        this.ceiling = ceiling;
        this.notes = notes;
        this.name = name;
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

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isActive() {
        return active;
    }

    public double getMargin() {
        return margin;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getName() {
        return name;
    }

    public AllocationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationSnapshotStatus status) {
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

    public boolean canMoveTo(AllocationSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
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

    public void moveTo(AllocationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedValue() {
        return Math.round((double) graceDays * margin * 100.0) / 100.0;
    }

    public AllocationSnapshot copy() {
        return new AllocationSnapshot(
                code,
                label,
                costCenter,
                archived,
                graceDays,
                fxRate,
                active,
                margin,
                ceiling,
                notes,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
