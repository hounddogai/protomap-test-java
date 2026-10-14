package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.text.Text;

/** A lenient headcount plan summary. Its code is unique within a tenant. */
public final class LenientHeadcountPlanSummary {
    private String code;
    private final String name;
    private double floorValue;
    private final String label;
    private int capacity;
    private LenientHeadcountPlanSummaryStatus status;

    public LenientHeadcountPlanSummary(
            String code,
            String name,
            double floorValue,
            String label,
            int capacity,
            LenientHeadcountPlanSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.label = label;
        this.capacity = capacity;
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

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getLabel() {
        return label;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public LenientHeadcountPlanSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(LenientHeadcountPlanSummaryStatus status) {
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

    public boolean canMoveTo(LenientHeadcountPlanSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == LenientHeadcountPlanSummaryStatus.PUBLISHED || next == LenientHeadcountPlanSummaryStatus.RETIRED;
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

    public void moveTo(LenientHeadcountPlanSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient headcount plan summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient headcount plan summary", code);
    }

    public double weightedLoad() {
        return Math.round(((double) capacity - floorValue) * 100.0) / 100.0;
    }

    public LenientHeadcountPlanSummary copy() {
        return new LenientHeadcountPlanSummary(code, name, floorValue, label, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
