package com.acme.finance.fpna.allocation.summary;

import com.acme.finance.kit.text.Text;

/** The record of a rolling allocation summary and its current status. */
public final class RollingAllocationSummary {
    private String code;
    private String label;
    private final double minimum;
    private int tenorDays;
    private final int windowDays;
    private String reviewer;
    private final String currency;
    private final String checksum;
    private RollingAllocationSummaryStatus status;

    public RollingAllocationSummary(
            String code,
            String label,
            double minimum,
            int tenorDays,
            int windowDays,
            String reviewer,
            String currency,
            String checksum,
            RollingAllocationSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.tenorDays = tenorDays;
        this.windowDays = windowDays;
        this.reviewer = reviewer;
        this.currency = currency;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getCurrency() {
        return currency;
    }

    public String getChecksum() {
        return checksum;
    }

    public RollingAllocationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(RollingAllocationSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingAllocationSummaryStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingAllocationSummaryStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == RollingAllocationSummaryStatus.REJECTED;
            }
            case REJECTED -> {
                return next == RollingAllocationSummaryStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RollingAllocationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling allocation summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedVolume() {
        return Math.round(((double) windowDays - (double) tenorDays) * 100.0) / 100.0;
    }

    public RollingAllocationSummary copy() {
        return new RollingAllocationSummary(
                code,
                label,
                minimum,
                tenorDays,
                windowDays,
                reviewer,
                currency,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
