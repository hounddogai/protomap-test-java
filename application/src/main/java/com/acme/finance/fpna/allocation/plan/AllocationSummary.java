package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.text.Text;

/** The record of a allocation summary and its current status. */
public final class AllocationSummary {
    private final String code;
    private final String name;
    private final String externalRef;
    private final String segment;
    private final double discount;
    private AllocationSummaryStatus status;

    public AllocationSummary(
            String code,
            String name,
            String externalRef,
            String segment,
            double discount,
            AllocationSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.segment = segment;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSegment() {
        return segment;
    }

    public double getDiscount() {
        return discount;
    }

    public AllocationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationSummaryStatus status) {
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

    public boolean canMoveTo(AllocationSummaryStatus next) {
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
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == AllocationSummaryStatus.SUSPENDED || next == AllocationSummaryStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == AllocationSummaryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AllocationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return discount;
    }

    public AllocationSummary copy() {
        return new AllocationSummary(code, name, externalRef, segment, discount, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
