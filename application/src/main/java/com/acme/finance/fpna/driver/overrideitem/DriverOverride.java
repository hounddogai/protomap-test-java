package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.text.Text;

/** A driver override as the driver team keeps it. */
public final class DriverOverride {
    private final String code;
    private final String title;
    private final String reviewer;
    private final double minimum;
    private final String ownerId;
    private DriverOverrideStatus status;

    public DriverOverride(
            String code,
            String title,
            String reviewer,
            double minimum,
            String ownerId,
            DriverOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.minimum = minimum;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public DriverOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(DriverOverrideStatus status) {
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

    public boolean canMoveTo(DriverOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DriverOverrideStatus.CANCELLED;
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

    public void moveTo(DriverOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "driver override", code);
    }

    public double measuredValue() {
        return minimum;
    }

    public DriverOverride copy() {
        return new DriverOverride(code, title, reviewer, minimum, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
