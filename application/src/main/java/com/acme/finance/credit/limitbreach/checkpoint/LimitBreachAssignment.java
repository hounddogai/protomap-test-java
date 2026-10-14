package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.text.Text;

/** A limit breach assignment. Its code is unique within a tenant. */
public final class LimitBreachAssignment {
    private String code;
    private final String name;
    private int startsAt;
    private final int limit;
    private String currency;
    private double floorValue;
    private final String checksum;
    private final String summary;
    private final String contactEmail;
    private final boolean visible;
    private final String label;
    private LimitBreachAssignmentStatus status;

    public LimitBreachAssignment(
            String code,
            String name,
            int startsAt,
            int limit,
            String currency,
            double floorValue,
            String checksum,
            String summary,
            String contactEmail,
            boolean visible,
            String label,
            LimitBreachAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.limit = limit;
        this.currency = currency;
        this.floorValue = floorValue;
        this.checksum = checksum;
        this.summary = summary;
        this.contactEmail = contactEmail;
        this.visible = visible;
        this.label = label;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getLimit() {
        return limit;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getSummary() {
        return summary;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLabel() {
        return label;
    }

    public LimitBreachAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachAssignmentStatus status) {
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

    public boolean canMoveTo(LimitBreachAssignmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == LimitBreachAssignmentStatus.DRAINING;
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

    public void moveTo(LimitBreachAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) startsAt - (double) limit) * 100.0) / 100.0;
    }

    public LimitBreachAssignment copy() {
        return new LimitBreachAssignment(
                code,
                name,
                startsAt,
                limit,
                currency,
                floorValue,
                checksum,
                summary,
                contactEmail,
                visible,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
