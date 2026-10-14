package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.text.Text;

/** One batched nav group, with what the planners need to act on it. */
public final class BatchedNavGroup {
    private final String code;
    private final String title;
    private final String costCenter;
    private final String currency;
    private final boolean archived;
    private final double floorValue;
    private final boolean active;
    private BatchedNavGroupStatus status;

    public BatchedNavGroup(
            String code,
            String title,
            String costCenter,
            String currency,
            boolean archived,
            double floorValue,
            boolean active,
            BatchedNavGroupStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.currency = currency;
        this.archived = archived;
        this.floorValue = floorValue;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isActive() {
        return active;
    }

    public BatchedNavGroupStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedNavGroupStatus status) {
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

    public boolean canMoveTo(BatchedNavGroupStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedNavGroupStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == BatchedNavGroupStatus.IN_PROGRESS || next == BatchedNavGroupStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == BatchedNavGroupStatus.COMPLETED || next == BatchedNavGroupStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == BatchedNavGroupStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BatchedNavGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched nav group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return floorValue;
    }

    public BatchedNavGroup copy() {
        return new BatchedNavGroup(code, title, costCenter, currency, archived, floorValue, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
