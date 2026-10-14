package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.text.Text;

/** One fallback headcount plan summary, with what the planners need to act on it. */
public final class FallbackHeadcountPlanSummary {
    private final String code;
    private final String label;
    private final boolean pinned;
    private final String unit;
    private final boolean visible;
    private final String segment;
    private final int retries;
    private final double taxRate;
    private final double threshold;
    private final int capacity;
    private int startsAt;
    private FallbackHeadcountPlanSummaryStatus status;

    public FallbackHeadcountPlanSummary(
            String code,
            String label,
            boolean pinned,
            String unit,
            boolean visible,
            String segment,
            int retries,
            double taxRate,
            double threshold,
            int capacity,
            int startsAt,
            FallbackHeadcountPlanSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.unit = unit;
        this.visible = visible;
        this.segment = segment;
        this.retries = retries;
        this.taxRate = taxRate;
        this.threshold = threshold;
        this.capacity = capacity;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSegment() {
        return segment;
    }

    public int getRetries() {
        return retries;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public FallbackHeadcountPlanSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackHeadcountPlanSummaryStatus status) {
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

    public boolean canMoveTo(FallbackHeadcountPlanSummaryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FallbackHeadcountPlanSummaryStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == FallbackHeadcountPlanSummaryStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FallbackHeadcountPlanSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback headcount plan summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveTotal() {
        return Math.round(((double) retries - (double) startsAt) * 100.0) / 100.0;
    }

    public FallbackHeadcountPlanSummary copy() {
        return new FallbackHeadcountPlanSummary(
                code,
                label,
                pinned,
                unit,
                visible,
                segment,
                retries,
                taxRate,
                threshold,
                capacity,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
