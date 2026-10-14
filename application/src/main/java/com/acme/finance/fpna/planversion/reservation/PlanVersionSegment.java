package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.text.Text;

/** A plan version segment. Its code is unique within a tenant. */
public final class PlanVersionSegment {
    private final String code;
    private final String title;
    private final String name;
    private final String unit;
    private final String label;
    private final String invoiceRef;
    private final String channel;
    private final String locale;
    private final double ratio;
    private final String notes;
    private PlanVersionSegmentStatus status;

    public PlanVersionSegment(
            String code,
            String title,
            String name,
            String unit,
            String label,
            String invoiceRef,
            String channel,
            String locale,
            double ratio,
            String notes,
            PlanVersionSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.unit = unit;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.channel = channel;
        this.locale = locale;
        this.ratio = ratio;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getChannel() {
        return channel;
    }

    public String getLocale() {
        return locale;
    }

    public double getRatio() {
        return ratio;
    }

    public String getNotes() {
        return notes;
    }

    public PlanVersionSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionSegmentStatus status) {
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

    public boolean canMoveTo(PlanVersionSegmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PlanVersionSegmentStatus.ACTIVE || next == PlanVersionSegmentStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PlanVersionSegmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return ratio;
    }

    public PlanVersionSegment copy() {
        return new PlanVersionSegment(
                code,
                title,
                name,
                unit,
                label,
                invoiceRef,
                channel,
                locale,
                ratio,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
