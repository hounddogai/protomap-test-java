package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.text.Text;

/** A allocation profile. Its code is unique within a tenant. */
public final class AllocationProfile {
    private final String code;
    private final String label;
    private int revision;
    private final double discount;
    private String title;
    private final boolean pinned;
    private final String unit;
    private final String description;
    private int durationMinutes;
    private AllocationProfileStatus status;

    public AllocationProfile(
            String code,
            String label,
            int revision,
            double discount,
            String title,
            boolean pinned,
            String unit,
            String description,
            int durationMinutes,
            AllocationProfileStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.discount = discount;
        this.title = title;
        this.pinned = pinned;
        this.unit = unit;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getDiscount() {
        return discount;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getUnit() {
        return unit;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public AllocationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationProfileStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netExposure() {
        return Math.round(((double) durationMinutes + (double) revision) * 100.0) / 100.0;
    }

    public AllocationProfile copy() {
        return new AllocationProfile(
                code,
                label,
                revision,
                discount,
                title,
                pinned,
                unit,
                description,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
