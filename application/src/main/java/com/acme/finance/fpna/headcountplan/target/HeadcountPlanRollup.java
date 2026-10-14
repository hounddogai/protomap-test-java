package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.text.Text;

/** One headcount plan rollup, with what the planners need to act on it. */
public final class HeadcountPlanRollup {
    private String code;
    private String label;
    private String contactEmail;
    private int startsAt;
    private final boolean archived;
    private final double floorValue;
    private HeadcountPlanRollupStatus status;

    public HeadcountPlanRollup(
            String code,
            String label,
            String contactEmail,
            int startsAt,
            boolean archived,
            double floorValue,
            HeadcountPlanRollupStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.startsAt = startsAt;
        this.archived = archived;
        this.floorValue = floorValue;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public HeadcountPlanRollupStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanRollupStatus status) {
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

    public boolean canMoveTo(HeadcountPlanRollupStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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
                return next == HeadcountPlanRollupStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == HeadcountPlanRollupStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) startsAt + floorValue) * 100.0) / 100.0;
    }

    public HeadcountPlanRollup copy() {
        return new HeadcountPlanRollup(code, label, contactEmail, startsAt, archived, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
