package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.kit.text.Text;

/** A lenient amortization summary. Its code is unique within a tenant. */
public final class LenientAmortizationSummary {
    private String code;
    private String title;
    private final double rate;
    private double minimum;
    private int revision;
    private LenientAmortizationSummaryStatus status;

    public LenientAmortizationSummary(
            String code,
            String title,
            double rate,
            double minimum,
            int revision,
            LenientAmortizationSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.minimum = minimum;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRate() {
        return rate;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public LenientAmortizationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(LenientAmortizationSummaryStatus status) {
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

    public boolean canMoveTo(LenientAmortizationSummaryStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LenientAmortizationSummaryStatus.WARMING || next == LenientAmortizationSummaryStatus.STOPPED;
            }
            case WARMING -> {
                return next == LenientAmortizationSummaryStatus.READY || next == LenientAmortizationSummaryStatus.STOPPED;
            }
            case READY -> {
                return next == LenientAmortizationSummaryStatus.DRAINING;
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

    public void moveTo(LenientAmortizationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient amortization summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "lenient amortization summary", code);
    }

    public double adjustedVolume() {
        return Math.round((minimum + (double) revision) * 100.0) / 100.0;
    }

    public LenientAmortizationSummary copy() {
        return new LenientAmortizationSummary(code, title, rate, minimum, revision, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
