package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.text.Text;

/** One scheduled limit breach segment, with what the planners need to act on it. */
public final class ScheduledLimitBreachSegment {
    private final String code;
    private final String name;
    private int quantity;
    private int revision;
    private String invoiceRef;
    private String phone;
    private final String ownerId;
    private final int attempts;
    private final boolean visible;
    private ScheduledLimitBreachSegmentStatus status;

    public ScheduledLimitBreachSegment(
            String code,
            String name,
            int quantity,
            int revision,
            String invoiceRef,
            String phone,
            String ownerId,
            int attempts,
            boolean visible,
            ScheduledLimitBreachSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.revision = revision;
        this.invoiceRef = invoiceRef;
        this.phone = phone;
        this.ownerId = ownerId;
        this.attempts = attempts;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isVisible() {
        return visible;
    }

    public ScheduledLimitBreachSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledLimitBreachSegmentStatus status) {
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

    public boolean canMoveTo(ScheduledLimitBreachSegmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ScheduledLimitBreachSegmentStatus.PENDING || next == ScheduledLimitBreachSegmentStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ScheduledLimitBreachSegmentStatus.SUSPENDED || next == ScheduledLimitBreachSegmentStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == ScheduledLimitBreachSegmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledLimitBreachSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled limit breach segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "scheduled limit breach segment", code);
    }

    public double projectedTotal() {
        return Math.round(((double) attempts + (double) quantity) * 100.0) / 100.0;
    }

    public ScheduledLimitBreachSegment copy() {
        return new ScheduledLimitBreachSegment(
                code,
                name,
                quantity,
                revision,
                invoiceRef,
                phone,
                ownerId,
                attempts,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
