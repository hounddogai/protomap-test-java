package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.kit.text.Text;

/** One elimination group, with what the planners need to act on it. */
public final class EliminationGroup {
    private final String code;
    private final String label;
    private final String title;
    private final String locale;
    private final double floorValue;
    private final double approvalLimit;
    private final int priority;
    private final double weight;
    private final String timezone;
    private EliminationGroupStatus status;

    public EliminationGroup(
            String code,
            String label,
            String title,
            String locale,
            double floorValue,
            double approvalLimit,
            int priority,
            double weight,
            String timezone,
            EliminationGroupStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.locale = locale;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.priority = priority;
        this.weight = weight;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public String getLocale() {
        return locale;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getPriority() {
        return priority;
    }

    public double getWeight() {
        return weight;
    }

    public String getTimezone() {
        return timezone;
    }

    public EliminationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationGroupStatus status) {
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

    public boolean canMoveTo(EliminationGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == EliminationGroupStatus.STOPPED;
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

    public void moveTo(EliminationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedExposure() {
        return Math.round(weight * floorValue * 100.0) / 100.0;
    }

    public EliminationGroup copy() {
        return new EliminationGroup(
                code,
                label,
                title,
                locale,
                floorValue,
                approvalLimit,
                priority,
                weight,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
