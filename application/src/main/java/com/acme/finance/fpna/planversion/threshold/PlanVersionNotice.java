package com.acme.finance.fpna.planversion.threshold;

import com.acme.finance.kit.text.Text;

/** One plan version notice, with what the planners need to act on it. */
public final class PlanVersionNotice {
    private final String code;
    private final String label;
    private final String segment;
    private final String name;
    private final double maximum;
    private final int quantity;
    private PlanVersionNoticeStatus status;

    public PlanVersionNotice(
            String code,
            String label,
            String segment,
            String name,
            double maximum,
            int quantity,
            PlanVersionNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.name = name;
        this.maximum = maximum;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public String getName() {
        return name;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getQuantity() {
        return quantity;
    }

    public PlanVersionNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PlanVersionNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PlanVersionNoticeStatus.PUBLISHED || next == PlanVersionNoticeStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "plan version notice", code);
    }

    public double projectedTotal() {
        return Math.round(((double) quantity - maximum) * 100.0) / 100.0;
    }

    public PlanVersionNotice copy() {
        return new PlanVersionNotice(code, label, segment, name, maximum, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
