package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.text.Text;

/** A strict distribution summary. Its code is unique within a tenant. */
public final class StrictDistributionSummary {
    private final String code;
    private final String label;
    private final double approvalLimit;
    private int graceDays;
    private String source;
    private final double rate;
    private String segment;
    private StrictDistributionSummaryStatus status;

    public StrictDistributionSummary(
            String code,
            String label,
            double approvalLimit,
            int graceDays,
            String source,
            double rate,
            String segment,
            StrictDistributionSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.graceDays = graceDays;
        this.source = source;
        this.rate = rate;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getRate() {
        return rate;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public StrictDistributionSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(StrictDistributionSummaryStatus status) {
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

    public boolean canMoveTo(StrictDistributionSummaryStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StrictDistributionSummaryStatus.APPROVED || next == StrictDistributionSummaryStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == StrictDistributionSummaryStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StrictDistributionSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict distribution summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((double) graceDays * rate * 100.0) / 100.0;
    }

    public StrictDistributionSummary copy() {
        return new StrictDistributionSummary(code, label, approvalLimit, graceDays, source, rate, segment, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
