package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.text.Text;

/** The record of a driver milestone and its current status. */
public final class DriverMilestone {
    private final String code;
    private final String name;
    private final String entityCode;
    private final int sequence;
    private final double principal;
    private final String title;
    private final double maximum;
    private DriverMilestoneStatus status;

    public DriverMilestone(
            String code,
            String name,
            String entityCode,
            int sequence,
            double principal,
            String title,
            double maximum,
            DriverMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.sequence = sequence;
        this.principal = principal;
        this.title = title;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getSequence() {
        return sequence;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getTitle() {
        return title;
    }

    public double getMaximum() {
        return maximum;
    }

    public DriverMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(DriverMilestoneStatus status) {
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

    public boolean canMoveTo(DriverMilestoneStatus next) {
        switch (status) {
            case NEW -> {
                return next == DriverMilestoneStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DriverMilestoneStatus.DONE;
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

    public void moveTo(DriverMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "driver milestone", code);
    }

    public double projectedLoad() {
        return Math.round((principal + (double) sequence) * 100.0) / 100.0;
    }

    public DriverMilestone copy() {
        return new DriverMilestone(code, name, entityCode, sequence, principal, title, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
